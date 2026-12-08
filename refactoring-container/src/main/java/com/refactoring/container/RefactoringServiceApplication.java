package com.refactoring.container;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "com.refactoring",
        "com.refactoring.data.access.adapter"
})
@EntityScan(basePackages = "com.refactoring.data.access.entity")
@EnableJpaRepositories(basePackages = "com.refactoring.data.access.repository")
public class RefactoringServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RefactoringServiceApplication.class, args);
    }

}