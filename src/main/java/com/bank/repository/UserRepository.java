package com.bank.repository;

import com.bank.exception.UserNotFoundException;
import com.bank.model.Account;
import com.bank.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class UserRepository implements IUserRepository {

    private final Map<Long, User> storage = new ConcurrentHashMap<>();
    private final Map<String, Long> loginIndex = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public boolean existsByLogin(String login) {
        return loginIndex.containsKey(login.toLowerCase());
    }

    @Override
    public User save(User user) {
        if (user.getId() == null) {
            user.setId(idGenerator.getAndIncrement());
        }
        storage.put(user.getId(), user);
        return user;
    }

    @Override
    public Optional<User> findById(Long id) {
        return storage.values().stream()
                .filter(u -> u.getId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<User> findByLogin(String login) {
        return storage.values().stream()
                .filter(u -> u.getLogin().equals(login))
                .findFirst();
    }

    @Override
    public void delete(Long id) {

        User removed = storage.remove(id);
        if (removed == null) {
            throw new UserNotFoundException(id);
        }
        System.out.println("Deleted user with ID: { " + id + " }");
    }

    @Override
    public List<User> findAll() {
        return storage.values().stream()
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}
