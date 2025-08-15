package com.bank.controller;

import com.bank.command.Command;
import com.bank.exception.*;
import com.bank.model.Account;
import com.bank.model.User;
import com.bank.service.AccountService;
import com.bank.service.TransactionService;
import com.bank.service.UserService;
import com.bank.util.ConsoleInput;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ConsoleController {
    private final UserService userService;
    private final AccountService accountService;
    private final TransactionService transactionService;
    private final ConsoleInput consoleInput;

    public void start() {
        System.out.println("Добро пожаловать в банковскую систему!");
        Command.printAllCommands();

        while (true) {
            try {
                String input = consoleInput.readLine("\nВведите команду (или HELP для списка команд): ");
                Command command;

                try {
                    command = Command.fromCode(input.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("Неизвестная команда. Введите HELP для списка команд.");
                    continue;
                }

                if (command == Command.EXIT) {
                    System.out.println("Завершение работы...");
                    return;
                }

                processCommand(command);
            } catch (UserExistsException | UserNotFoundException | AccountNotFoundException |
                     InsufficientFundsException | InvalidAmountException | LastAccountException e) {
                System.out.println("Ошибка: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Произошла непредвиденная ошибка: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void processCommand(Command command) throws
            UserExistsException, UserNotFoundException, AccountNotFoundException,
            InsufficientFundsException, InvalidAmountException, LastAccountException {

        switch (command) {
            case USER_CREATE:
                createUser();
                break;
            case SHOW_ALL_USERS:
                showAllUsers();
                break;
            case ACCOUNT_CREATE:
                createAccount();
                break;
            case ACCOUNT_CLOSE:
                closeAccount();
                break;
            case ACCOUNT_DEPOSIT:
                deposit();
                break;
            case ACCOUNT_WITHDRAW:
                withdraw();
                break;
            case ACCOUNT_TRANSFER:
                transfer();
                break;
            case SHOW_ALL_ACCOUNTS:
                showAllAccounts();
                break;
            case HELP:
                Command.printAllCommands();
                break;
            default:
                System.out.println("Команда еще не реализована");
        }
    }

    private void showAllAccounts() {
        List<Account> accounts = accountService.getAllAccounts();
        if (accounts.isEmpty()) {
            System.out.println("Счета не найдены");
        } else {
            System.out.println("Список всех счетов:");
            accounts.forEach(account -> {
                System.out.println(account);
                // Или более красивое форматирование:
                System.out.printf("ID: %d, UserID: %d, Balance: %.2f, Active: %s%n",
                        account.getId(),
                        account.getUserId(),
                        account.getMoneyAmount(),
                        account.isActive() ? "Да" : "Нет");
            });
        }
    }

    private void createUser() throws UserExistsException {
        String login = consoleInput.readLine("Введите логин пользователя: ");
        User user = userService.createUser(login);
        System.out.println("Пользователь создан: " + user);
    }

    private void showAllUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("Пользователи не найдены");
        } else {
            System.out.println("Список пользователей:");
            users.forEach(System.out::println);
        }
    }

    private void createAccount() throws UserNotFoundException {
        Long userId = consoleInput.readLong("Введите ID пользователя: ");
        Account account = accountService.createAccount(userId);
        System.out.println("Счет создан: " + account);
    }

    private void closeAccount() throws AccountNotFoundException, LastAccountException {
        Long accountId = consoleInput.readLong("Введите ID счета для закрытия: ");
        accountService.closeAccount(accountId);
        System.out.println("Счет успешно закрыт");
    }

    private void deposit() throws AccountNotFoundException, InvalidAmountException {
        Long accountId = consoleInput.readLong("Введите ID счета: ");
        BigDecimal amount = consoleInput.readDecimal("Введите сумму для пополнения: ");
        transactionService.deposit(accountId, amount);
        System.out.printf("Счет %d успешно пополнен на %.2f%n", accountId, amount);
    }

    private void withdraw() throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException {
        Long accountId = consoleInput.readLong("Введите ID счета: ");
        BigDecimal amount = consoleInput.readDecimal("Введите сумму для снятия: ");
        transactionService.withdraw(accountId, amount);
        System.out.printf("Со счета %d успешно снято %.2f%n", accountId, amount);
    }

    private void transfer() throws AccountNotFoundException, InsufficientFundsException, InvalidAmountException {
        Long fromAccountId = consoleInput.readLong("Введите ID счета отправителя: ");
        Long toAccountId = consoleInput.readLong("Введите ID счета получателя: ");
        BigDecimal amount = consoleInput.readDecimal("Введите сумму перевода: ");
        transactionService.transfer(fromAccountId, toAccountId, amount);
        System.out.printf("Перевод %.2f с счета %d на счет %d выполнен успешно%n",
                amount, fromAccountId, toAccountId);
    }
}