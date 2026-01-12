package com.ufund.api.ufundapi.controller;

import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ufund.api.ufundapi.Persistence.UserDAO;
import com.ufund.api.ufundapi.model.User;

@RestController
@RequestMapping("users")
public class UsersController {

    private final UserDAO userdao;
    private static final Logger LOG = Logger.getLogger(UsersController.class.getName());

    public UsersController(UserDAO userdao) {
        this.userdao = userdao;
    }

    @GetMapping("")
    public ResponseEntity<User[]> getUsers() {
        LOG.info("GET /users");
        try {
            User[] users = userdao.getUsersArray();
            return new ResponseEntity<>(users, HttpStatus.OK);
        } catch (IOException e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //Responds to the GET request and retreives all Users in the JSON file and their information
//Responds to the GET request and retreives all Users in the JSON file and their information
@PostMapping("")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        LOG.info("POST /Users " + user);
        try {
            User new_user = userdao.createUser(user);
            if (new_user != null) {
                return new ResponseEntity<>(new_user, HttpStatus.CREATED);
            } else {
                return new ResponseEntity<>(HttpStatus.CONFLICT);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    //Creates a User from the parameter User object
    //If the User usn't null then repsond with Http status CREATED
    //Creates a User from the parameter User object
    //If the User usn't null then repsond with Http status CREATED
@PostMapping("/login") 
public ResponseEntity<User> login(@RequestBody User user) throws IOException {
    LOG.info("POST/Users/login" + user); {
        User loggedInUser = this.userdao.Login(user.getUsername(), user.getPassword());
        if (loggedInUser != null) {
            return new ResponseEntity<>(loggedInUser, HttpStatus.OK);  
        } else {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED); 
        }
    }
}
//Responds with Http status OK if the provided user's username and password match up with that of in the JSON
//Responds with Http status UNAUTHORIZED otherwise
//Responds with Http status OK if the provided user's username and password match up with that of in the JSON
//Responds with Http status UNAUTHORIZED otherwise
@DeleteMapping("/{username}")
    public ResponseEntity<User> deleteNeed(@PathVariable String username) {
        LOG.info("DELETE /Users/" + username);
        try {
            boolean user = userdao.deleteUser(username);
            if (user) {
                return new ResponseEntity<>(HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{username}/Basket/add")
    public ResponseEntity<User> addToBasket(@PathVariable String username, @RequestBody Map<Integer, Integer> item) {
        LOG.info("POST /users/" + username + "/Basket/add " + item);
        try {
            User user = userdao.getUser(username);
            if (user != null) {
                int needID = item.keySet().iterator().next();
                int quantity = item.get(needID);
                user.addToBasket(needID, quantity);
                userdao.updateUser(user);
                return new ResponseEntity<>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{username}/Basket/remove")
    public ResponseEntity<User> removeFromBasket(@PathVariable String username, @RequestBody Map<Integer, Integer> item) {
        LOG.info("POST /users/" + username + "/Basket/remove " + item);
        try {
            User user = userdao.getUser(username);
            if (user != null) {
                int needID = item.keySet().iterator().next();
                int quantity = item.get(needID);
                user.removeFromBasket(needID, quantity);
                userdao.updateUser(user);
                return new ResponseEntity<>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{username}/Basket")
    public ResponseEntity<Map<Integer,Integer>> getBasket(@PathVariable String username) {
        LOG.info("GET /users/" + username + "/Basket/ ");
        try {
            User user = userdao.getUser(username);
            if (user != null) {
                return new ResponseEntity<>(user.getBasket(), HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/{username}/Basket/clear")
    public ResponseEntity<User> clearBasket(@PathVariable String username) {
        LOG.info("POST /users/" + username + "/Basket/clear");
        try {
            User user = userdao.getUser(username);
            if (user != null) {
                // Perform checkout logic BEFORE clearing basket
                userdao.checkout(user); // <-- This updates total.json
                user.clearBasket(); // THEN clear the basket
                userdao.updateUser(user); // Save user with empty basket
    
                return new ResponseEntity<>(user, HttpStatus.OK);
            } else {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{username}")
    public ResponseEntity<Map<Integer,Integer>> getNeed(@PathVariable String username) {
        LOG.info("GET /users/" + username);
        try {
            Map<Integer,Integer> needsBasket = userdao.getBasket(username);

            if (needsBasket != null)
                return new ResponseEntity<>(needsBasket,HttpStatus.OK);
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        catch(IOException e) {
            LOG.log(Level.SEVERE,e.getLocalizedMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //Responds to the DELETE request by deleting the User with the specificed username in the parameter
    //Responds with Http status OK if successful
    //Otherwise responds with Http status NOT_FOUND
    @GetMapping("/")
    public String home() {
        return "Welcome to the uFund API!";
    }
}
