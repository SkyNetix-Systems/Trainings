# Spring Security + JWT + RBAC — Book Management Project

A small classroom REST API that demonstrates the core topics from the **Spring Security Handbook**:
- `SecurityFilterChain` and stateless API security
- username/password authentication through `AuthenticationManager`
- `UserDetailsService` backed by JPA
- BCrypt password hashing
- signed JWT creation and bearer-token validation
- database-backed RBAC: users → roles → permissions
- URL authorization and method security with `@PreAuthorize`
- 401 vs 403 behavior and basic testing

The project uses Java 21, Spring Boot 3.5.x, Spring Security 6.x concepts, Maven and an in-memory H2 database.

## 1. Open and run

1. Extract the ZIP.
2. Open the extracted folder in IntelliJ IDEA.
3. Select JDK 21 in **File → Project Structure → Project SDK**.
4. Allow IntelliJ to import the Maven project.
5. Run `SecurityDemoApplication`, or run:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:securitydemo`
- User: `sa`
- Password: leave blank

The H2 console is enabled for local classroom demonstration only.

## 2. Demo users

| Username | Password | Role | Permissions |
|---|---|---|---|
| `student` | `Student@123` | `ROLE_STUDENT` | `book:read` |
| `admin` | `Admin@123` | `ROLE_ADMIN` | `book:read`, `book:write`, `admin:dashboard` |

These credentials are for local learning only. Do not use them in a deployed application.

## 3. Test the APIs

### Login as student

```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "student",
  "password": "Student@123"
}
```

Copy `accessToken` from the response.

### Read books — student is allowed

```http
GET http://localhost:8080/api/books
Authorization: Bearer <STUDENT_TOKEN>
```

### Create a book — student is forbidden

```http
POST http://localhost:8080/api/books
Authorization: Bearer <STUDENT_TOKEN>
Content-Type: application/json

{
  "title": "Spring Security in Practice",
  "author": "Training Team"
}
```

Expected: **403 Forbidden**. The student is authenticated, but does not have `book:write`.

### Login as admin, then create a book

```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "Admin@123"
}
```

Use the returned token:

```http
POST http://localhost:8080/api/books
Authorization: Bearer <ADMIN_TOKEN>
Content-Type: application/json

{
  "title": "Spring Security in Practice",
  "author": "Training Team"
}
```

Expected: **201 Created**.

### Admin dashboard

```http
GET http://localhost:8080/api/admin/dashboard
Authorization: Bearer <ADMIN_TOKEN>
```

A student token should receive **403 Forbidden**.

## 4. Understand the RBAC database

The handbook describes five core RBAC tables. This project maps them with JPA:

```text
app_users
  id, username, password_hash, enabled

roles
  id, code, description

permissions
  id, code, description

user_roles
  user_id, role_id

role_permissions
  role_id, permission_id
```

The `Book` table is application data, not part of RBAC.

## 5. Request flow

```text
POST /api/auth/login
        |
        v
AuthenticationManager
        |
        v
DaoAuthenticationProvider
        |
        +--> DatabaseUserDetailsService
        |         |
        |         +--> app_users
        |         +--> user_roles --> roles
        |                              |
        |                              +--> role_permissions --> permissions
        |
        +--> BCryptPasswordEncoder verifies password
        |
        v
JwtService creates signed JWT
        |
        v
Client sends Authorization: Bearer <token>
        |
        v
BearerTokenAuthenticationFilter
        |
        v
JwtDecoder validates signature, issuer and expiry
        |
        v
JwtAuthenticationConverter maps authorities
        |
        v
SecurityFilterChain + @PreAuthorize
        |
        v
Controller / Service
```

## 6. Where to look in the code

| Topic | File |
|---|---|
| Application entry point | `SecurityDemoApplication.java` |
| Filter chain, password encoder, JWT encoder/decoder | `config/SecurityConfig.java` |
| DB-backed user loading and authority mapping | `security/DatabaseUserDetailsService.java` |
| JWT claim creation | `security/JwtService.java` |
| Login endpoint | `controller/AuthController.java` |
| RBAC entities | `entity/AppUser.java`, `Role.java`, `Permission.java` |
| Method-level authorization | `service/BookService.java` |
| Demo records | `config/DataInitializer.java` |

## 7. Student exercises

1. Add a `book:delete` permission and assign it only to `ROLE_ADMIN`.
2. Add `DELETE /api/books/{id}` and protect it with `@PreAuthorize("hasAuthority('book:delete')")`.
3. Create a `ROLE_EDITOR` role with `book:read` and `book:write`.
4. Add an endpoint that returns the currently authenticated username and authorities.
5. Change the JWT lifetime from 30 minutes to 5 minutes and test an expired token.
6. Send a request without a token (401), with a student token to the admin endpoint (403), and with an admin token (200).
7. Explain why decoding a JWT is not the same as validating its signature.
8. Add tests for both allowed and denied requests.

## 8. Important security notes

- This is a teaching project, not a production-ready identity platform.
- The demo uses a symmetric HS256 key for simple local learning. In production, protect and rotate keys; consider asymmetric signing and a trusted issuer/JWKS arrangement.
- The application disables CSRF because this is a stateless bearer-token API. Cookie-based browser authentication needs a deliberate CSRF strategy.
- The access token is short-lived, but this demo does not implement refresh tokens or revocation.
- H2 is used to keep setup easy. Replace it with a managed database and migrations for a real application.
- Do not log tokens or passwords, and do not commit real secrets.
- URL rules and method rules are both included intentionally. Method security protects the service operation even if it is called through another entry point.

## 9. Handbook alignment

The implementation follows these sections of the supplied handbook:
- Chapters 4, 6, 7 and 8: `SecurityFilterChain`, `AuthenticationManager`, `UserDetailsService`, BCrypt.
- Chapters 11–14: roles, authorities, database RBAC, request authorization and method security.
- Chapters 17 and 20: JWT structure, validation and resource-server support.
- Chapter 29: security testing and proving allowed/denied behavior.
- Part VII, topics 1 and 2: username/password authentication and JWT authentication.

The handbook recommends Spring Security's resource-server support instead of manually parsing bearer tokens in a custom filter. This project follows that approach.
