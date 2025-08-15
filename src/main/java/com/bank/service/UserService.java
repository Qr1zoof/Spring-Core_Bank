package com.bank.service;

import com.bank.exception.UserExistsException;
import com.bank.model.User;
import com.bank.repository.IUserRepository;
import com.bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final IUserRepository userRepository;

    @Override
    public User createUser(String login) throws UserExistsException {
        if (userRepository.existsByLogin(login)) {
            throw new UserExistsException(login);
        }
        User user = new User(login);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUser(Long userId) {
        return userRepository.findById(userId);
    }
}
