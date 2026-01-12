package com.ufund.api.ufundapi;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.ufund.api.ufundapi.model.User;

@Tag("Model-tier")
public class UserTest {
    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = new User("Bob", "bobiscool32!", true);
    }

    @Test
    public void testGetUsername(){
        // setup
        String expected = "Bob";

        // invoke
        String actual = testUser.getUsername();

        //analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testAdmin(){
        // setup
        boolean expected = true;

        // invoke
        boolean actual = testUser.admin();

        //analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testGetPassword(){
        // setup
        String expected = "bobiscool32!";

        // invoke
        String actual = testUser.getPassword();

        //analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testGetBasket(){
        // setup
        Map<Integer,Integer> expected = new HashMap<>();

        // invoke
        Map<Integer,Integer> actual = testUser.getBasket();

        //analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testAddToBasket(){
        // setup
        int need_id = 12;
        int quantity = 5;

        // invoke
        testUser.addToBasket(need_id, quantity);
        Map<Integer,Integer> basket = testUser.getBasket();
        int actual = basket.get(need_id);


        //analyze
        assertEquals(quantity, actual);
    }

    @Test
    public void testRemoveFromBasket(){
        // setup
        int need_id = 12;
        int quantity = 5;
        testUser.addToBasket(need_id, quantity);
        int expected = 0;

        // invoke
        testUser.removeFromBasket(need_id, quantity);
        Map<Integer,Integer> basket = testUser.getBasket();
        int actual = basket.size();

        //analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testToString(){
        // setup
        String username = testUser.getUsername();
        String password = testUser.getPassword();
        String expected = "User [Username="+ username + ",isAdmin=true,password="+password+"]";

        // invoke
        String actual = testUser.toString();

        //analyze
        assertEquals(expected, actual);
    }





}
