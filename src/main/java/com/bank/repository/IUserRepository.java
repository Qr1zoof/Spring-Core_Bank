package com.bank.repository;

import com.bank.model.Account;
import com.bank.model.User;

import java.util.List;
import java.util.Optional;

public interface IUserRepository {

    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByLogin(String login);
    boolean existsByLogin(String login);
    List<User> findAll();
    void delete(Long id);
    boolean existsById(Long id);
}
