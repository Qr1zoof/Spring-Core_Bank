package com.bank.exception;


import lombok.Getter;

@Getter
public class UserExistsException extends RuntimeException {
    private final String login;

    public UserExistsException(String login) {
        super(String.format("Пользователь с логином '%s' уже существует", login));
        this.login = login;
    }

    public UserExistsException(String login, Throwable cause) {
        super(String.format("Пользователь с логином '%s' уже существует", login), cause);
        this.login = login;
    }
}
