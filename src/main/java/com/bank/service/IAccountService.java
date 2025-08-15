package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.LastAccountException;
import com.bank.exception.UserNotFoundException;
import com.bank.model.Account;

import java.util.List;


public interface IAccountService {
    Account createAccount(Long userId) throws UserNotFoundException;
    void closeAccount(Long accountId) throws AccountNotFoundException, LastAccountException;
    List<Account> getUserAccounts(Long userId);
    List<Account> getAllAccounts();
}
