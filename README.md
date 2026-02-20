# Product API

## Overview
This project is a secure RESTful Product Management API built using Spring Boot.  
It provides full CRUD operations for Products with JWT authentication, refresh token rotation, role-based authorization, Swagger documentation, Docker deployment, and automated testing.

---

## Tech Stack
Java 21  
Spring Boot 3.5  
Spring Security (JWT + Refresh Token)  
Spring Data JPA (Hibernate)  
MySQL 8  
H2 Database (Testing)  
Swagger / OpenAPI  
Docker & Docker Compose  
JUnit 5

---

## Security
• JWT Access Token (short-lived)  
• Refresh Token rotation  
• Password encryption using BCrypt  
• Role-Based Authorization
- USER → Read products
- ADMIN → Create, Update, Delete products

---

## API Endpoints

### Authentication
POST /api/v1/auth/register  
POST /api/v1/auth/login  
POST /api/v1/auth/refresh

### Products
GET /api/v1/products  
GET /api/v1/products/{id}  
POST /api/v1/products  
PUT /api/v1/products/{id}  
DELETE /api/v1/products/{id}

Pagination example:
```
/api/v1/products?page=0&size=10
```

---

## Swagger Documentation
After running the application:
```
http://localhost:8080/swagger-ui/index.html
```

---

## Run Locally

Build the project:
```
./mvnw clean package
```

Run the application:
```
./mvnw spring-boot:run
```

---

## Run Using Docker
```
./mvnw clean package
docker compose up --build
```

Swagger URL:
```
http://localhost:8080/swagger-ui/index.html
```

---

## Testing
Tests use H2 in-memory database.

Run tests:
```
./mvnw test
```

Includes:
• Service layer test  
• Integration test using MockMvc

---

## Architecture
Layered architecture:

Controller → Service → Repository → Database

• DTOs used to avoid exposing entities  
• Global exception handling implemented  
• Input validation using Jakarta Validation  
• Standardized error response format

---

## Assignment Coverage
Clean architecture  
RESTful API design  
JWT security with refresh tokens  
Role-based authorization  
Pagination support  
Swagger documentation  
Docker deployment  
Unit and integration tests

---

## Author
Udayraj Ghuge