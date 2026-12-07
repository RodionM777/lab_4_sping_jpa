package com.example.lab4;

import com.example.lab4.config.AppConfig;
import com.example.lab4.runner.CliRunner;
import com.example.lab4.runner.DataInitializer;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // AnnotationConfigApplicationContext is the plain Spring IoC container
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            DataInitializer initializer = context.getBean(DataInitializer.class);
            initializer.seedData();

            CliRunner cliRunner = context.getBean(CliRunner.class);
            cliRunner.runInteractiveLoop();
        }
    }
}