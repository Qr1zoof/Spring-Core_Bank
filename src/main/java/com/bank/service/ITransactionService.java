package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;

import java.math.BigDecimal;
import java.util.Optional;

public interface ITransactionService {

    void deposit(Long accountId, BigDecimal amount)
            throws AccountNotFoundException, InvalidAmountException;

    void withdraw(Long accountId, BigDecimal amount)
            throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException;

    void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount)
            throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException;
}
