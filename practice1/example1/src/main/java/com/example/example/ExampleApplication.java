package com.example.example;

import com.example.example.model.SavingsRecord;
import com.example.example.service.SavingsService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExampleApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(SavingsService savingsService) {
        return (args) -> {
            // Initial sample data
            savingsService.addRecord(new SavingsRecord(115L, "Jasper Diaz", 15000.0, 5, "Savings-Deluxe"));
            savingsService.addRecord(new SavingsRecord(112L, "Zanip Mendez", 5000.0, 2, "Savings-Deluxe"));
            savingsService.addRecord(new SavingsRecord(113L, "Geronima Esper", 6000.0, 5, "Savings-Regular"));
        };
    }
}
