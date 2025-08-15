package com.bank.config;

import com.bank.util.IdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.math.BigDecimal;
import java.util.Scanner;

@Configuration
@ComponentScan("com.bank")
@PropertySource("classpath:application.properties")
public class AppConfig {


    @Bean
    public Scanner scanner() {
        return new Scanner(System.in);
    }


    @Bean
    public IdGenerator idGenerator() {
        return new IdGenerator();
    }


    @Bean
    public BigDecimal defaultInitialBalance() {
        return new BigDecimal("1000.00");
    }
}