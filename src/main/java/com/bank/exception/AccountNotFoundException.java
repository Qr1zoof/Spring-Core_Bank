package com.bank.exception;


import lombok.Getter;

@Getter
public class AccountNotFoundException extends RuntimeException {
    private final Long accountId;

    public AccountNotFoundException(Long accountId) {
        super("Аккаунт с ID " + accountId + " не найден");
        this.accountId = accountId;
    }
}
