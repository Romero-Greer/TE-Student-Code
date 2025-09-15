package com.techelevator.quoteserver.dao;

import com.techelevator.quoteserver.model.RegisterUserDto;
import com.techelevator.quoteserver.model.User;

import java.util.List;

public interface UserDao {

    List<User> getUsers();

    User getUserById(int id);

    User getUserByUsername(String username);

    User createUser(RegisterUserDto user);
}
