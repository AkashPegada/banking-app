# Banking Application – Spring Boot (MySQL)

A modular and production-ready Banking Application built using Java, Spring Boot, and MySQL. The project follows a clean layered architecture with DTOs, mappers, services, repositories, and global exception handling. This is a strong portfolio project demonstrating backend engineering skills.

---

## 🚀 Features

- Create Bank Accounts
- Deposit / Withdraw Money
- Fetch Account Details
- DTO-based request/response models
- Controller → Service → Repository layered architecture
- Centralized global exception handling
- Consistent error response JSON
- Model mapping using custom Mapper classes
- MySQL database integration

---

## 📁 Project Structure

```
banking-app/
├── src/
│   ├── main/
│   │   ├── java/com/akash/banking/
│   │   │   ├── accountdto/       # DTOs for requests/responses
│   │   │   ├── controller/       # REST Controllers
│   │   │   ├── entity/           # JPA Entities
│   │   │   ├── exception/        # Custom exceptions + global handler
│   │   │   ├── mapper/           # Entity <-> DTO converters
│   │   │   ├── repository/       # Spring Data JPA Repositories
│   │   │   ├── service/          # Business logic layer
│   │   │   └── BankingAppApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       ├── templates/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── README.md
└── .gitignore
```

---

## 🧩 Exception Response Format

Every error returns this uniform structure:

```json
{
  "timestamp": "2025-10-23T14:25:31",
  "message": "Account not found",
  "details": "/api/accounts/999",
  "errorCode": "ACCOUNT_NOT_FOUND"
}
```

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- IntelliJ IDEA

---

## ⚙️ MySQL Configuration (`application.properties`)

```
spring.datasource.url=jdbc:mysql://localhost:3306/bankingdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

Change username/password as needed.

---

## ▶️ Run the Application

### Step 1: Start MySQL
Create a database:

```sql
CREATE DATABASE bankingdb;
```

### Step 2: Build & Run

```
mvn spring-boot:run
```

App will run on:

```
http://localhost:8080
```

---

## 📌 API Endpoints

| Method | Endpoint                   | Description          |
|--------|----------------------------|----------------------|
| POST   | /api/accounts              | Create account       |
| GET    | /api/accounts/{id}         | Get account details  |
| POST   | /api/accounts/deposit      | Deposit money        |
| POST   | /api/accounts/withdraw     | Withdraw money       |

---

## 🧱 Architecture Overview

- **Controller Layer**  
  Handles HTTP requests and responses.
- **DTO Layer (`accountdto`)**  
  Ensures clean separation between API models and database entities.
- **Service Layer**  
  Business logic, validation, transaction rules.
- **Repository Layer**  
  Interfaces extending Spring Data JPA.
- **Entity Layer**  
  Represents database tables using JPA annotations.
- **Mapper Layer**  
  Converts between DTOs and Entities.
- **Exception Layer**  
  Centralized global exception handling using `@ControllerAdvice`.

---

## 📜 Version Control Practices

- Meaningful commit messages
- Structured Git history
- `.gitignore` includes target/, IDE files, logs
- Separate branches for new features

---

## 📄 License

Open-source. You may use it for learning, interviews, or portfolio projects.

