package com.bank.model;

import lombok.*;


import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Account {
    private Long id;
    private Long userId;
    private BigDecimal moneyAmount = BigDecimal.ZERO;;
    private boolean active = true;

    public void deactivate() {
        this.active = false;
    }

    public Account(Long userId, BigDecimal moneyAmount) {
        this.userId = userId;
        this.moneyAmount = moneyAmount;
    }

    @Override
    public String toString() {
        return String.format(
                "Account[id=%d, userId=%d, balance=%.2f, active=%s]",
                id, userId, moneyAmount, active
        );
    }
}
