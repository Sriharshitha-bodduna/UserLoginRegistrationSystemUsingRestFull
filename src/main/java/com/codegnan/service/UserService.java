package com.codegnan.service;

import java.util.List;
import com.codegnan.model.User;

public interface UserService {

    User register(User user);

    User login(String email, String password);

    List<User> getAllUsers();

    User getById(Integer id);

    User updateUser(Integer id, User user);

    void deleteUser(Integer id);
}

