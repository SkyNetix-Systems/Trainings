package com.skynetix.crud.config;

import com.skynetix.crud.entity.Employee;
import com.skynetix.crud.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadSampleEmployees(EmployeeRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Employee(
                        "Aarav Sharma", "aarav@example.com", "Engineering"));
                repository.save(new Employee(
                        "Diya Patel", "diya@example.com", "Human Resources"));
                repository.save(new Employee(
                        "Kabir Mehta", "kabir@example.com", "Finance"));
            }
        };
    }
}
