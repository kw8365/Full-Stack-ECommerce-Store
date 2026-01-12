// package com.ufund.api.ufundapi;
// import static org.junit.jupiter.api.Assertions.assertEquals;

// import java.util.Map;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Tag;
// import org.junit.jupiter.api.Test;

// import com.ufund.api.ufundapi.model.User;

// @Tag("Model-tier")
// public class UserTest_Johnathan {
//     private User user;

//     @BeforeEach
//     void setUp() {
//         user = new User("Bob", "bobiscool32!", true);
//     }

//     @Test
//     void testConstructor() {
//         assertEquals("Bob", user.getUsername());
//         assertEquals("bobiscool32", user.getPassword());
//         assertEquals(true, user.admin());

//     }


//     @Test
//     void testToString() {
//         String expected = "User [Username=Bob,isAdmin=true]";
//         assertEquals(expected, user.toString());
//     }
// }