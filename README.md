# Finance Data Processing Backend API

This is a Spring Boot application acting as a backend API for a finance dashboard. It features role-based access control, JWT authentication, and financial record management using an SQLite database.

## Prerequisites
- Java 17 or higher
- Maven 3.8+ (or you can use the IDE to run it directly)
- SQLite (The driver will automatically create the database file `finance.db` in the project root)

## Architecture & Tech Stack
- **Java 17** & **Spring Boot 3.2.4**
- **Spring Security** & **JJWT** for Authentication and Authorization
- **Spring Data JPA** & **Hibernate**
- **SQLite** as the database layer (In-project persistent `.db` file)

## Assumptions Made
1. Roles include `VIEWER`, `ANALYST`, and `ADMIN`.
2. Viewers can only view records and dashboard summaries.
3. Analysts and Admins can create, update, and delete financial records. Only Admins should logically manage users, although currently user registration is opened to demonstrate RBAC easily.
4. Database uses SQLite for ease of setup as per request (the IDE SSMS or DBeaver can open the `finance.db` file located in the root).
5. Passwords rely on BCrypt hashing.

## Setup Instructions
1. Navigate to the project root directory.
2. Build the project using Maven:
   ```bash
   mvn clean install
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
   Or run the `FinanceApplication.java` main method from your IDE.
4. The server runs on `http://localhost:8080`.

## API Endpoints Overview

### 1. Auth & Registration
**Register a new user:**
```bash
curl -X POST http://localhost:8080/api/auth/register \
-H "Content-Type: application/json" \
-d '{"username": "adminUser", "password": "password123", "role": "ADMIN"}'
```

**Login to get JWT Token:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"username": "adminUser", "password": "password123"}'
```
*Copy the `token` from the response and use it as a Bearer token in the following requests.*

### 2. Financial Records
**Create a Record (Requires Analyst or Admin Role):**
```bash
curl -X POST http://localhost:8080/api/records \
-H "Authorization: Bearer <your_jwt_token>" \
-H "Content-Type: application/json" \
-d '{
  "amount": 2500.00,
  "type": "INCOME",
  "category": "Salary",
  "date": "2026-04-01",
  "notes": "April Salary"
}'
```

**Get All Records (Requires Viewer, Analyst, or Admin):**
```bash
curl -X GET http://localhost:8080/api/records \
-H "Authorization: Bearer <your_jwt_token>"
```

### 3. Dashboard Summaries
**Get Dashboard Summary (Requires Viewer, Analyst, or Admin):**
```bash
curl -X GET http://localhost:8080/api/dashboard/summary \
-H "Authorization: Bearer <your_jwt_token>"
```
