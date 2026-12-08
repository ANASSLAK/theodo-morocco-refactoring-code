package com.refactoring.container;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.refactoring")

public class RefactoringServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RefactoringServiceApplication.class, args);
    }

}