package com.bank.exception;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class InvalidAmountException extends RuntimeException {
    private final BigDecimal invalidAmount;

    public InvalidAmountException(BigDecimal invalidAmount) {
        super("Формат суммы не распознан");
        this.invalidAmount = invalidAmount;
    }

    public InvalidAmountException(String message) {
        super(message);
        this.invalidAmount = null;
    }

    public BigDecimal getInvalidAmount() {
        return invalidAmount;
    }
}
