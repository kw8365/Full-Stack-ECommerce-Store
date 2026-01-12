package com.ufund.api.ufundapi;

import com.ufund.api.ufundapi.Persistence.UserDAO;
import com.ufund.api.ufundapi.controller.UsersController;
import com.ufund.api.ufundapi.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@Tag("Controller-tier")
public class UserControllerTest {
    @Mock
    private UserDAO userDAO;

    @InjectMocks
    private UsersController usersController;

    private AutoCloseable closeable;

    private User mockUser;

    @BeforeEach
    public void setup() {
        closeable = MockitoAnnotations.openMocks(this);
        mockUser = new User("john_doe", "password123", true);
    }

    @Test
    public void testGetUsersSuccess() throws IOException {
        User[] users = new User[] { mockUser };
        when(userDAO.getUsersArray()).thenReturn(users);

        ResponseEntity<User[]> response = usersController.getUsers();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertArrayEquals(users, response.getBody());
    }

    @Test
    public void testGetUsersError() throws IOException {
        when(userDAO.getUsersArray()).thenThrow(IOException.class);

        ResponseEntity<User[]> response = usersController.getUsers();

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testCreateUserConflict() throws IOException {
        when(userDAO.createUser(mockUser)).thenReturn(null);

        ResponseEntity<User> response = usersController.createUser(mockUser);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }

    @Test
    public void testGetUsers() throws IOException {
        when(userDAO.getUsersArray()).thenThrow(IOException.class);

        ResponseEntity<User[]> response = usersController.getUsers();

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testCreateUserSuccess() throws IOException {
        when(userDAO.createUser(mockUser)).thenReturn(mockUser);

        ResponseEntity<User> response = usersController.createUser(mockUser);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(mockUser, response.getBody());
    }

    @Test
    public void testLoginSuccess() throws IOException {
        when(userDAO.Login("john_doe", "password123")).thenReturn(mockUser);

        ResponseEntity<User> response = usersController.login(mockUser);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(mockUser, response.getBody());
    }

    @Test
    public void testLoginFailure() throws IOException {
        when(userDAO.Login("john_doe", "password123")).thenReturn(null);

        ResponseEntity<User> response = usersController.login(mockUser);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
    }

    @Test
    public void testDeleteUserSuccess() throws IOException {
        when(userDAO.deleteUser("john_doe")).thenReturn(true);

        ResponseEntity<User> response = usersController.deleteNeed("john_doe");

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testAddToBasketSuccess() throws IOException {
        when(userDAO.getUser("john_doe")).thenReturn(mockUser);

        Map<Integer, Integer> item = Map.of(1, 2);
        ResponseEntity<User> response = usersController.addToBasket("john_doe", item);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testRemoveFromBasketUserNotFound() throws IOException {
        when(userDAO.getUser("john_doe")).thenReturn(null);

        Map<Integer, Integer> item = Map.of(1, 1);
        ResponseEntity<User> response = usersController.removeFromBasket("john_doe", item);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testRemoveFromBasketSuccess() throws IOException {
        when(userDAO.getUser("john_doe")).thenReturn(mockUser);

        Map<Integer, Integer> item = Map.of(1, 1);
        ResponseEntity<User> response = usersController.removeFromBasket("john_doe", item);

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testGetBasketSuccess() throws IOException {
        mockUser = new User("john_doe", "password123", true);
        when(userDAO.getUser("john_doe")).thenReturn(mockUser);

        ResponseEntity<Map<Integer, Integer>> response = usersController.getBasket("john_doe");

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testClearBasketSuccess() throws IOException {
        when(userDAO.getUser("john_doe")).thenReturn(mockUser);

        ResponseEntity<User> response = usersController.clearBasket("john_doe");

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    public void testClearBasketNotFound() throws IOException {
        when(userDAO.getUser("john_doe")).thenReturn(null);

        ResponseEntity<User> response = usersController.clearBasket("john_doe");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    public void testGetNeedSuccess() throws IOException {
        Map<Integer, Integer> basket = new HashMap<>();
        when(userDAO.getBasket("john_doe")).thenReturn(basket);

        ResponseEntity<Map<Integer, Integer>> response = usersController.getNeed("john_doe");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(basket, response.getBody());
    }

    @Test
    public void testGetNeedHandlesError() throws IOException {
        when(userDAO.getBasket("john_doe")).thenThrow(new IOException("Test IO Exception"));
        ResponseEntity<Map<Integer, Integer>> response = usersController.getNeed("john_doe");
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }

    @Test
    public void testHome() {
        assertEquals("Welcome to the uFund API!", usersController.home());
    }
}
