package com.ufund.api.ufundapi.model;

import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

    @JsonProperty("isAdmin")
    private boolean admin;
    //Weather or not the User is an admin
    @JsonProperty("Username")
    private String username;
    //the username of the User
    @JsonProperty("Password")
    private String password;
    //the user's password
    private Map<Integer, Integer> basket;
    static final String STRING_FORMAT = "User [Username=%s,isAdmin=%b,password=%s]";

    public User(String Username, String Password, boolean admin) {
        this.username = Username;
        this.admin = admin;
        this.password = Password;
        this.basket = new HashMap<>();
    }
//Creating a new User involves assigning a username, password, and weather or not they are admin

    public String getUsername() {
        return username;
    }

    public boolean admin() {
        return admin;
    }

    public String getPassword() {
        return password;
    }

    public void addToBasket(int need_id, int quantity) {
        int newQuantity;
        try{
            newQuantity = this.basket.get(need_id) + quantity;
        }catch (Exception e){
            newQuantity = quantity;
        }
        this.basket.put(need_id, newQuantity);
    }

    public void removeFromBasket(int need_id, int quantity) {
        try{
            int newQuantity = this.basket.get(need_id) - quantity;
            this.basket.put(need_id,newQuantity);
            if (newQuantity < 1) {
                this.basket.remove(need_id);
            }
        } catch(Exception e){

        }
    }

    public void clearBasket(){
        this.basket.clear();
    }

    public Map<Integer,Integer> getBasket(){
        return this.basket;
    }

    @Override
    public boolean equals(Object obj){
        if(obj instanceof User){
            User other = (User)obj;
            return username.equals(other.username) && password.equals(other.password) && admin == other.admin;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format(STRING_FORMAT, this.username, this.admin, this.password);
    }
}
