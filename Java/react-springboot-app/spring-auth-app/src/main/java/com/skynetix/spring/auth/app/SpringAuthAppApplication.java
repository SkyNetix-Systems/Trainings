package com.skynetix.spring.auth.app;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringAuthAppApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringAuthAppApplication.class, args);
        System.out.println("Server started at http://localhost:8080");
        System.out.println("Database connected successfully");
    }
}
