# React + Spring Boot + H2 CRUD Demo

A small teaching project demonstrating a React frontend calling Spring Boot REST APIs backed by an **in-memory H2 database**.

## Features
- Create an employee
- List all employees
- Update an employee
- Delete an employee
- H2 in-memory database (data resets when the backend stops)
- React + Axios frontend
- Spring Data JPA + Spring Web backend

## Requirements
- Java 17+
- Maven 3.8+
- Node.js 18+

## 1. Start Spring Boot backend

Open a terminal:

```bash
cd backend
mvn spring-boot:run
```

Backend API: http://localhost:8080/api/employees  
H2 console: http://localhost:8080/h2-console

H2 console connection details:
- JDBC URL: `jdbc:h2:mem:employeedb`
- User Name: `sa`
- Password: leave blank

## 2. Start React frontend

Open a second terminal:

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173

## REST API endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get one employee |
| POST | `/api/employees` | Create employee |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Important note about H2

This project uses an in-memory database. Employee records are stored only while the Spring Boot application is running. Restarting the backend clears the data and the sample records are inserted again.
