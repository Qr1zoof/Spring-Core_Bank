package com.bank;

import com.bank.controller.ConsoleController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BankApp {
    public static void main(String[] args) {
        try (var context = new AnnotationConfigApplicationContext("com.bank.config")) {
            ConsoleController controller = context.getBean(ConsoleController.class);
            controller.start();
        }
    }
}