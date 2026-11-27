# Thymeleaf Student Management – Full-Stack CRUD

A beginner-friendly server-rendered full-stack application using Java 17, Spring Boot 3.2.3, Spring MVC, Thymeleaf, Spring Data JPA, Hibernate, MySQL and Bootstrap 5.

## Features
- List students
- Add a student
- Edit a student
- Delete a student
- Server-side form validation
- Flash success messages
- MySQL persistence through Spring Data JPA

## Prerequisites
- JDK 17
- IntelliJ IDEA
- Maven 3.6+ (or Maven Wrapper)
- MySQL Server and MySQL Workbench
- Internet access for Maven dependencies and Bootstrap CDN

## Database
The application connects to `studentdb`. The JDBC URL uses `createDatabaseIfNotExist=true`, so MySQL creates the database if the account has permission. For a classroom setup, you can also run:

```sql
CREATE DATABASE studentdb;
```

Default local settings are in `application.properties`:
- URL: `jdbc:mysql://localhost:3306/studentdb`
- username: `root`
- password: `root`

Change these values to match your local MySQL setup. Prefer environment variables for credentials:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Never use the classroom default password in a shared or production environment.

## Run
From the project folder:

```powershell
mvn clean package
mvn spring-boot:run
```

Or open the folder in IntelliJ as a Maven project and run `StudentManagementApplication`.

Open: http://localhost:8080/students

## Main packages
- `entity`: JPA entity and validation constraints
- `repository`: Spring Data JPA repository
- `service`: business operations and transaction boundary
- `controller`: Spring MVC routes and model binding
- `templates/students`: Thymeleaf pages
- `static/css`: custom stylesheet

## CRUD routes
- GET `/students` – list
- GET `/students/new` – show create form
- POST `/students` – create
- GET `/students/edit/{id}` – show edit form
- POST `/students/{id}` – update
- POST `/students/delete/{id}` – delete

This is a teaching project, not a production-ready application. Add Spring Security/CSRF protection, database migrations, centralized error handling, tests, pagination and stronger deployment configuration before production use.
