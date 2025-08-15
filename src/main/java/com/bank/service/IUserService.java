package com.bank.service;

import com.bank.exception.UserExistsException;
import com.bank.model.User;

import java.util.List;
import java.util.Optional;

public interface IUserService {
    User createUser(String login) throws UserExistsException;
    List<User> getAllUsers();
    Optional<User> getUser(Long userId);
}
