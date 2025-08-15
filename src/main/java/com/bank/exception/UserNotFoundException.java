package com.bank.exception;


import lombok.Getter;

@Getter
public class UserNotFoundException extends RuntimeException {
    private final Long userId;

    public UserNotFoundException(Long userId) {
        super("Пользователь с ID " + userId + " не найден");
        this.userId = userId;
    }

    public UserNotFoundException(Long userId, Throwable cause) {
        super("Пользователь с ID " + userId + " не найден", cause);
        this.userId = userId;
    }
}
