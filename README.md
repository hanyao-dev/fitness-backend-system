# 🏋️ Fitness Management System

> A production-style Spring Boot REST API for fitness management with JWT authentication, MySQL, Docker, and Spring Security.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3-green)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-success)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)
![Docker](https://img.shields.io/badge/Docker-Enabled-2496ED)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## 📖 Overview

Fitness Management System is a backend REST API built with Spring Boot.

The project demonstrates modern backend development practices including:

- JWT Authentication
- RESTful API Design
- Spring Security
- Spring Data JPA
- MySQL
- Docker
- Layered Architecture

This project is continuously improved as part of my backend engineering portfolio.

---

# ✨ Features

### Authentication

- User Registration
- User Login
- JWT Token Authentication
- BCrypt Password Encryption

### User

- Get Current User Information

### Workout

- Create Workout
- Update Workout
- Delete Workout
- View Workout List

---

# 🛠 Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java 17 |
| Framework | Spring Boot 3 |
| Security | Spring Security + JWT |
| Database | MySQL 8 |
| ORM | Spring Data JPA (Hibernate) |
| Build Tool | Maven |
| Container | Docker |
| API | RESTful API |

---

# 📂 Project Structure

```
src
├── main
│   ├── java
│   │   └── com.fitness.management
│   │       ├── config
│   │       ├── controller
│   │       ├── dto
│   │       ├── entity
│   │       ├── repository
│   │       ├── security
│   │       ├── service
│   │       └── util
│   └── resources
```

---

# 🏗 Architecture

```
Client
    │
    ▼
Spring Security (JWT)
    │
    ▼
Controller
    │
    ▼
Service
    │
    ▼
Repository
    │
    ▼
MySQL
```

---

# 🚀 Getting Started

## 1. Clone Repository

```bash
git clone https://github.com/hanyao-dev/fitness-backend-system.git
```

---

## 2. Start MySQL

```bash
docker compose up -d
```

---

## 3. Run Spring Boot

```bash
mvn spring-boot:run
```

---

# 🔐 Authentication API

## Register

```
POST /auth/register
```

Example Request

```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "Password123"
}
```

---

## Login

```
POST /auth/login
```

Example Request

```json
{
  "usernameOrEmail": "testuser",
  "password": "Password123"
}
```

Example Response

```json
{
  "token": "xxxxx",
  "tokenType": "Bearer"
}
```

---

# 📌 Current Progress

- ✅ User Authentication
- ✅ JWT Authorization
- ✅ Spring Security
- ✅ MySQL Integration
- ✅ Docker Support
- ✅ RESTful API
- ✅ Layered Architecture

---

# 📅 Roadmap

## Version 1.1

- [ ] Swagger / OpenAPI
- [ ] Global Exception Handler
- [ ] Unified API Response
- [ ] Validation Enhancement

## Version 1.2

- [ ] Unit Test
- [ ] Integration Test
- [ ] GitHub Actions
- [ ] Maven Wrapper

## Version 2.0

- [ ] Refresh Token
- [ ] Role-Based Authorization
- [ ] Redis Cache
- [ ] Pagination
- [ ] Search API

---

# 👨‍💻 Author

**Han Yao**

- GitHub: https://github.com/hanyao-dev

---

# ⭐ Why This Project?

This project is built as a long-term backend engineering portfolio to demonstrate production-style Java backend development practices, including clean architecture, authentication, database design, containerization, and software engineering best practices.
