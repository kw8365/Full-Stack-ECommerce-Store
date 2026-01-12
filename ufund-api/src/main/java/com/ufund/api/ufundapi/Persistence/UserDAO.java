package com.ufund.api.ufundapi.Persistence;
import java.io.IOException;
import java.util.Map;

import com.ufund.api.ufundapi.model.User;
public interface UserDAO {
    User createUser(User user) throws IOException;

    User Login(String username,String password) throws IOException;

    boolean deleteUser(String username) throws IOException;
    User[] getUsersArray() throws IOException;
    User getUser(String username) throws IOException;
    boolean updateUser(User user) throws IOException;
    Map<Integer,Integer> getBasket(String username) throws IOException;
    void checkout(User user) throws IOException;
}