package com.ufund.api.ufundapi;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.ufund.api.ufundapi.Persistence.UserFileDAO;
import com.ufund.api.ufundapi.model.User;

@Tag("Persistence-tier")
public class UserFileDAOTest {
    UserFileDAO testUserFileDAO;
    User[] testUsers;

    @BeforeEach
    public void setUp() throws IOException {
        ObjectMapper mockObjectMapper = mock(ObjectMapper.class);

        testUsers = new User[3];
        testUsers[0] = new User("kiefer1","sup1",true);
        testUsers[1] = new User("kiefer2","sup2",false);
        testUsers[2] = new User("kiefer3","sup3",false);


        when(mockObjectMapper
            .readValue(new File("doesnt_matter.txt"),User[].class))
                .thenReturn(testUsers);

                testUserFileDAO = new UserFileDAO("doesnt_matter.txt",mockObjectMapper);
    }

    @Test
    public void testGetUsersArray(){
        // Setup

        // Invoke
        User[] actual = testUserFileDAO.getUsersArray();

        // Analyze
        assertArrayEquals(testUsers, actual);
    }

    @Test
    public void testDeleteUser() throws IOException{
        // Setup
        String username = "kiefer1";
        int expected = 2;
    
        // Invoke
        testUserFileDAO.deleteUser(username);
        User[] newUsers = testUserFileDAO.getUsersArray();
        int actual = newUsers.length;

        // Analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testGetUser() throws IOException{
        // Setup
        User expected = new User("kiefer1","sup1",true);

        // Invoke
        User actual = testUserFileDAO.getUser("kiefer1");

        // Analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testCreateUser() throws IOException{
        // Setup
        User newUser = new User("kiefer4","sup4",true);
        int expected = 4;
    
        // Invoke
        testUserFileDAO.createUser(newUser);
        int actual = testUserFileDAO.getUsersArray().length;
        
        // Analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testLogin() throws IOException{
        // setup 
        User expected = new User("kiefer1","sup1",true);
        String username = "kiefer1";
        String password = "sup1";

        // invoke
        User actual = testUserFileDAO.Login(username, password);

        // analyze
        assertEquals(expected, actual);

    }

    @Test
    public void testUpdateUser() throws IOException{
        // Setup
        User newUser = new User("kiefer1","sup4",true);
        boolean expected = true; 
    
        // Invoke
        boolean actual = testUserFileDAO.updateUser(newUser);

        
        // Analyze
        assertEquals(expected, actual);
    }

    @Test
    public void testGetBasket() throws IOException{
        // setup
        Map<Integer,Integer> expected = new HashMap<>();

        // invoke
        Map<Integer,Integer> actual = testUserFileDAO.getBasket("kiefer1");

        // Analyze
        assertEquals(expected , actual);

    }


}
