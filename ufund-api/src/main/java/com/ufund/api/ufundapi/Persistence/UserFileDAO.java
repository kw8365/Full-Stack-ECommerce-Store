package com.ufund.api.ufundapi.Persistence;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ufund.api.ufundapi.model.Need;
import com.ufund.api.ufundapi.model.User;

@Component
public class UserFileDAO implements UserDAO {

    private final ObjectMapper objectmapper;
    Map<String, User> users;
    private String filename;
    @Autowired
    private NeedsFileDAO needsDAO;
    @Autowired
    private ProgressFileDAO progressDao;
    public UserFileDAO(@Value("${users.file}") String filename, ObjectMapper objectmapper) throws IOException {
        this.objectmapper = objectmapper;
        this.filename = filename;
        load();
    }
    //Creates a UserFile data access object
    @Override
    public User[] getUsersArray() {
        return getUsersArray(null);
    }
    //Creates an array of Users from the tree map for any Users that contains the string parameter containsText
    private User[] getUsersArray(String containsText) { // if containsText == null, no filter
        ArrayList<User> usersArrayList = new ArrayList<>();

        for (User user : users.values()) {
            if (containsText == null || user.getUsername().contains(containsText)) {
                usersArrayList.add(user);
            }
        }

        User[] heroArray = new User[usersArrayList.size()];
        usersArrayList.toArray(heroArray);
        return heroArray;
    }
    //Saves the Ueeds from the map into the file as an array of JSON objects
    //returns true if they were written successfully
    private boolean save() throws IOException {
        User[] usersArray = getUsersArray();
        // Serializes the Java Objects to JSON objects into the file
        // writeValue will thrown an IOException if there is an issue
        // with the file or reading from the file
        objectmapper.writeValue(new File(filename), usersArray);
        return true;
    }

    private void load() throws IOException {
        users = new TreeMap<>();
        User[] loadedUsers = this.objectmapper.readValue(new File(this.filename), User[].class);
        for (User user : loadedUsers) {
            this.users.put(user.getUsername(), user);
        }
    }
    //reads the JSON file and maps its content of Users into the treemap users
   @Override
    public boolean deleteUser(String username) throws IOException {
        synchronized (users) {
            if (users.containsKey(username)) {
                users.remove(username);
                return save();
            } else {
                return false;
            }
        }
    }
    //if the treemap users has a user with the parameter string username then that user will be removed and returned true.
    //false returned otherwise
    @Override
    public User createUser(User user) throws IOException {
        synchronized (users) {
            for (User existingUser : users.values()) {
                if (existingUser.getUsername().equals(user.getUsername())
                        && existingUser.getPassword().equals(user.getPassword())
                        && existingUser.admin() == user.admin()) {
                    return null;
                }
            }
            User newUser = new User(user.getUsername(), user.getPassword(), user.admin());
            users.put(user.getUsername(), newUser);
            save();
            return newUser;
        }
    }
    //If a user is being created that already exists in the JSON file then null will be returned as it shouldn't work.
    //Creates a new user with its parameters of username,password, and admin and puts it into the treemap of all the users in the JSON 
    @Override
    public User Login(String username, String password) throws IOException { 
        synchronized (users) {
            User user = users.get(username);
            if (user != null && user.getPassword().equals(password)) {
                return user; 
            }
            return null; 
        }
    }

    public User getUser(String username) throws IOException {
        synchronized (users) {
            return users.get(username);
        }
    }

    public boolean updateUser(User user) throws IOException {
        synchronized (users) {
            if (users.containsKey(user.getUsername())) {
                users.put(user.getUsername(), user);
                return save();
            } else {
                return false; // User not found
            }
        }
    }

    public Map<Integer,Integer> getBasket(String username) throws IOException{
        synchronized(users){
            User user = getUser(username);
            return user.getBasket();
        }
    }
public void checkout(User user) throws IOException {
    double total = 0;

    // Load DAOs

    for (Map.Entry<Integer, Integer> entry : user.getBasket().entrySet()) {
        int needId = entry.getKey();
        int quantity = entry.getValue();
        Need need = needsDAO.getNeed(needId);
        if (need != null) {
            total += need.getCost() * quantity;
        }
    }

    // Add to total raised and update
    progressDao.addToTotal(total);

    // Clear user's basket
    user.getBasket().clear();
    updateUser(user); // Save updated user to JSON
}
}
