package com.bank.model;


import lombok.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class User {

    private Long id;
    private String login;
    private List<Account> accounts = new ArrayList<>();

    public User(String login) {
        this.login = login;
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }
}
