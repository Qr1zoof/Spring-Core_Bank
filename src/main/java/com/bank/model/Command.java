package com.bank.command;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Command {
    USER_CREATE("USER_CREATE", "Создание нового пользователя"),
    SHOW_ALL_USERS("SHOW_ALL_USERS", "Отображение всех пользователей"),
    ACCOUNT_CREATE("ACCOUNT_CREATE", "Создание нового счета"),
    ACCOUNT_CLOSE("ACCOUNT_CLOSE", "Закрытие счета"),
    ACCOUNT_DEPOSIT("ACCOUNT_DEPOSIT", "Пополнение счета"),
    ACCOUNT_WITHDRAW("ACCOUNT_WITHDRAW", "Снятие средств"),
    ACCOUNT_TRANSFER("ACCOUNT_TRANSFER", "Перевод между счетами"),
    SHOW_ALL_ACCOUNTS("SHOW_ALL_ACCOUNTS", "Показать все счета"),
    HELP("HELP", "Показать список команд"),
    EXIT("EXIT", "Выход из программы");

    private final String code;
    private final String description;

    public static Command fromCode(String code) {
        for (Command cmd : values()) {
            if (cmd.getCode().equalsIgnoreCase(code)) {
                return cmd;
            }
        }
        throw new IllegalArgumentException("Unknown command: " + code);
    }

    public static void printAllCommands() {
        System.out.println("\nДоступные команды:");
        for (Command cmd : values()) {
            System.out.printf("%-20s - %s%n", cmd.getCode(), cmd.getDescription());
        }
    }
}