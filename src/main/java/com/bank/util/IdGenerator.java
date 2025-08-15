package com.bank.util;

import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicLong;


@Component
public class IdGenerator {
    private final AtomicLong userIdSequence = new AtomicLong(1000); // Начинаем с 1000
    private final AtomicLong accountIdSequence = new AtomicLong(10000); // Начинаем с 10000

    public long generateUserId() {
        return userIdSequence.getAndIncrement();
    }

    public long generateAccountId() {
        return accountIdSequence.getAndIncrement();
    }
}