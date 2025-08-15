package com.bank.repository;

import com.bank.model.Account;

import java.util.List;
import java.util.Optional;

public interface IAccountRepository {
    Account save(Account account);
    Optional<Account> findById(Long id);
    List<Account> findByUserId(Long userId);
    int countByUserId(Long userId);
    Optional<Account> getActiveAccount(Long id);
    Account deleteById(Long id);
    void delete(Long id);
    List<Account> findAll();

}
