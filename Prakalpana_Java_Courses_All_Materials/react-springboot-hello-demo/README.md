# React + Spring Boot Hello World Integration

A tiny demo: React calls a Spring Boot REST endpoint using Axios and displays the response.

## Requirements
- Java 17+
- Maven 3.8+
- Node.js 18+

## Run the backend
```bash
cd backend
mvn spring-boot:run
```
Backend: http://localhost:8080  
API: http://localhost:8080/api/hello

## Run the frontend
Open another terminal:
```bash
cd frontend
npm install
npm run dev
```
Frontend: http://localhost:5173

Click **Get Backend Message** to fetch the message from Spring Boot.

No database or other services are required.
