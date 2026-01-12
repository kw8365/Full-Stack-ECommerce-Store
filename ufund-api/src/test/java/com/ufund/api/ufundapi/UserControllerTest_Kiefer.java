package com.ufund.api.ufundapi;

import com.ufund.api.ufundapi.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;

import com.ufund.api.ufundapi.Persistence.UserDAO;
import com.ufund.api.ufundapi.controller.UsersController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@Tag("Controller-tier")
public class UserControllerTest_Kiefer {
    private UsersController controller;
    private UserDAO newuser;

    @BeforeEach
    public void setUp() {
        newuser = mock(UserDAO.class);
        controller = new UsersController(newuser);
    }

    @Test
    public void testCreateUser() throws IOException {
        User newuser2 = new User("Kiefer", "sup", true);
        when(newuser.createUser(newuser2)).thenReturn(newuser2);
        ResponseEntity<User> response = controller.createUser(newuser2);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(newuser2, response.getBody());
    }

    @Test
    public void testDeleteUser() throws IOException {
        when(newuser.deleteUser("Kiefer")).thenReturn(true);
        ResponseEntity<User> response = controller.deleteNeed("Kiefer");
        assertEquals(HttpStatus.OK.value(), response.getStatusCode());
    }
}