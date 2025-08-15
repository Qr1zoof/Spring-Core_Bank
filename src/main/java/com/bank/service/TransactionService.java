package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.exception.InvalidAmountException;
import com.bank.model.Account;
import com.bank.repository.IAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Service
@RequiredArgsConstructor
public class TransactionService implements ITransactionService {

    private final IAccountRepository accountRepository;
    private final BigDecimal transferCommission = new BigDecimal("0.015"); // 1.5%



    @Override
    public void deposit(Long accountId, BigDecimal amount)
            throws AccountNotFoundException, InvalidAmountException {
        System.out.println("Processing deposit to account: " + accountId);
        validateAmount(amount);

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));


        if (account.getMoneyAmount() == null) {
            account.setMoneyAmount(BigDecimal.ZERO);
        }

        account.setMoneyAmount(account.getMoneyAmount().add(amount));
        accountRepository.save(account);
        System.out.println("Successfully deposited " + amount + " to account " + accountId);
    }

    @Override
    public void withdraw(Long accountId, BigDecimal amount)
            throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException {
        validateAmount(amount);

        Account account = getActiveAccount(accountId);


        if (account.getMoneyAmount() == null) {
            account.setMoneyAmount(BigDecimal.ZERO);
        }

        if (account.getMoneyAmount().compareTo(amount) < 0) {
            throw new InsufficientFundsException(account.getMoneyAmount(), amount);
        }

        account.setMoneyAmount(account.getMoneyAmount().subtract(amount));
        accountRepository.save(account);
    }

    @Override
    public void transfer(Long fromAccountId, Long toAccountId, BigDecimal amount) throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException {

        validateAmount(amount);
        Account fromAccount = getActiveAccount(fromAccountId);
        Account toAccount = getActiveAccount(toAccountId);

        BigDecimal totalAmount = calculateTransferAmount(fromAccount, toAccount, amount);

        if (fromAccount.getMoneyAmount().compareTo(totalAmount) < 0) {
            throw new InsufficientFundsException(fromAccount.getMoneyAmount(), totalAmount);
        }

        fromAccount.setMoneyAmount(fromAccount.getMoneyAmount().subtract(totalAmount));
        toAccount.setMoneyAmount(toAccount.getMoneyAmount().add(amount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }



    private BigDecimal calculateTransferAmount(Account from, Account to, BigDecimal amount) {
        boolean sameUser = from.getUserId().equals(to.getUserId());
        return sameUser ? amount : amount.multiply(BigDecimal.ONE.add(transferCommission));
    }

    private Account getActiveAccount(Long accountId) throws AccountNotFoundException {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));
    }

    private void validateAmount(BigDecimal amount) throws InvalidAmountException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(amount != null ? amount : BigDecimal.ZERO);
        }
    }
}
