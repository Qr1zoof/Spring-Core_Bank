package com.bank.service;


import com.bank.exception.AccountNotFoundException;
import com.bank.exception.LastAccountException;
import com.bank.exception.UserNotFoundException;
import com.bank.model.Account;
import com.bank.repository.IAccountRepository;
import com.bank.repository.IUserRepository;
import com.bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService implements IAccountService {
    private final IAccountRepository accountRepository;
    private final IUserRepository userRepository;
    private final BigDecimal defaultInitialBalance; // Добавляем инъекцию

    @Override
    public Account createAccount(Long userId) throws UserNotFoundException {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException(userId);
        }
        Account account = new Account();
        account.setUserId(userId);
        account.setMoneyAmount(defaultInitialBalance);
        return accountRepository.save(account);
    }

    @Override
    public void closeAccount(Long accountId) throws AccountNotFoundException, LastAccountException {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));

        if (accountRepository.countByUserId(account.getUserId()) <= 1) {
            throw new LastAccountException(account.getUserId());
        }

        accountRepository.delete(accountId);
    }

    @Override
    public List<Account> getUserAccounts(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

}
