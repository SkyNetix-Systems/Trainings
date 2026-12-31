package com.skynetix.bookmgmt.config;

import com.skynetix.bookmgmt.entity.*;
import com.skynetix.bookmgmt.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedData(UserRepository users, RoleRepository roles,
                               PermissionRepository permissions, BookRepository books,
                               PasswordEncoder encoder) {
        return args -> seed(users, roles, permissions, books, encoder);
    }

    @Transactional
    void seed(UserRepository users, RoleRepository roles, PermissionRepository permissions,
              BookRepository books, PasswordEncoder encoder) {
        if (users.count() > 0) return;

        Permission read = permissions.save(new Permission("book:read", "Read the book catalogue"));
        Permission write = permissions.save(new Permission("book:write", "Create books"));
        Permission adminPermission = permissions.save(new Permission("admin:dashboard", "View admin dashboard"));

        Role student = new Role("ROLE_STUDENT", "Student role");
        student.addPermission(read);
        roles.save(student);

        Role admin = new Role("ROLE_ADMIN", "Administrator role");
        admin.addPermission(read);
        admin.addPermission(write);
        admin.addPermission(adminPermission);
        roles.save(admin);

        AppUser studentUser = new AppUser("student", encoder.encode("Student@123"));
        studentUser.addRole(student);
        users.save(studentUser);

        AppUser adminUser = new AppUser("admin", encoder.encode("Admin@123"));
        adminUser.addRole(admin);
        users.save(adminUser);

        if (books.count() == 0) {
            books.save(new Book("Clean Code", "Robert C. Martin"));
            books.save(new Book("Effective Java", "Joshua Bloch"));
        }
    }
}
