package com.bank.exception;


import lombok.Getter;

@Getter
public class LastAccountException extends RuntimeException {
    private final Long userId;
    private final int remainingAccounts;

    public LastAccountException(Long userId) {
        super(String.format(
                "Невозможно закрыть последний счёт пользователя ID %d",
                userId
        ));
        this.userId = userId;
        this.remainingAccounts = 1;
    }
}
