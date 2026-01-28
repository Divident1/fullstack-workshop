package com.example.taskmanager;

import com.example.taskmanager.ui.ConsoleUI;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Spring Boot Application Entry Point.
 */
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    /**
     * CommandLineRunner runs after Spring Boot starts.
     * This is how we run our console UI in a Spring Boot app.
     */
    @Bean
    public CommandLineRunner commandLineRunner(ConsoleUI consoleUI) {
        return args -> {
            consoleUI.run();
        };
    }
}
