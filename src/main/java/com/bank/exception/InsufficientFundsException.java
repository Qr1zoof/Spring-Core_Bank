package com.bank.exception;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter
@RequiredArgsConstructor
public class InsufficientFundsException extends RuntimeException {

    private final BigDecimal currentBalance;
    private final BigDecimal requiredAmount;

    @Override
    public String getMessage() {
        return String.format("Недостаточно средств. Текущий баланс: %.2f, требуется: %.2f",
                currentBalance, requiredAmount);
    }
}

    

