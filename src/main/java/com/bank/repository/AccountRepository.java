package com.bank.repository;

import com.bank.exception.UserNotFoundException;
import com.bank.model.Account;
import com.bank.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class AccountRepository implements IAccountRepository {

    private final Map<Long, Account> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Account save(Account account) {
        if (account.getId() == null) {
            account.setId(idGenerator.getAndIncrement());
        }
        storage.put(account.getId(), account);
        return account;
    }

    @Override
    public Optional<Account> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Account> findByUserId(Long userId) {
        return storage.values().stream()
                .filter(a -> a.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    @Override
    public int countByUserId(Long userId) {
        return (int) storage.values().stream()
                .filter(a -> a.getUserId().equals(userId))
                .count();
    }

    @Override
    public Optional<Account> getActiveAccount(Long id) {
        Account account = storage.get(id);
        if (account != null && account.isActive()) {
            System.out.println("[INFO] Found active account ID: " + id);
            return Optional.of(account);
        }
        System.out.println("[WARN] Account not found or inactive: " + id);
        return Optional.empty();
    }

    @Override
    public Account deleteById(Long id) {
        return null;
    }


    @Override
    public void delete(Long id) {
        Account removed = storage.remove(id);
        if (removed != null) {
            System.out.println("[DELETE] Removed account ID: " + id);
        } else {
            System.out.println("[DELETE] Account not found ID: " + id);
        }
    }

    @Override
    public List<Account> findAll() {
        return new ArrayList<>(storage.values());
    }
}
