# Fitness Backend System

![Java 17](https://img.shields.io/badge/Java-17-orange?style=flat-square)
![Spring Boot 3](https://img.shields.io/badge/Spring%20Boot-3-brightgreen?style=flat-square)
![JWT](https://img.shields.io/badge/Auth-JWT-blue?style=flat-square)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=flat-square)
![MySQL](https://img.shields.io/badge/Database-MySQL-4479A1?style=flat-square)

## Project Overview

Fitness Backend System is a production-style Spring Boot REST API for user authentication and fitness workout tracking.

The goal of this project is to demonstrate practical backend engineering skills beyond simple CRUD, including layered architecture, JWT-based authentication, Spring Security configuration, database persistence, integration testing, Docker-based local infrastructure, and deployment-ready project structure.

This backend is designed as a portfolio project that reflects real-world API development practices: secured endpoints, DTO-based request and response models, global exception handling, password encryption, and test coverage for authentication and protected workout flows.

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Security
- JWT
- BCrypt
- Spring Data JPA
- MySQL
- Maven
- Docker Compose
- JUnit 5
- Spring Boot Test
- H2 test database
- GitHub

## Architecture

```mermaid
flowchart TD
    Client["Client / API Consumer"] --> Controller["Controller Layer"]
    Controller --> Service["Service Layer"]
    Service --> Repository["Repository Layer"]
    Repository --> Database[("MySQL Database")]

    Security["JWT Authentication Filter"] --> Controller
    Service --> AuthService["JWT + BCrypt Services"]
```

```text
src/main/java/com/fitness/management
+-- config        # Security configuration and global exception handling
+-- controller    # REST API endpoints
+-- dto           # Request and response models
+-- exception     # Domain-specific exceptions
+-- model         # JPA entities
+-- repository    # Spring Data JPA repositories
+-- security      # JWT generation and request filtering
+-- service       # Business logic
```

## Database Design

```mermaid
erDiagram
    users ||--o{ workout_logs : owns
    workout_logs ||--o{ workout_details : contains

    users {
        bigint id PK
        varchar username UK
        varchar email UK
        varchar password
    }

    workout_logs {
        bigint id PK
        date date
        varchar type
        bigint user_id FK
    }

    workout_details {
        bigint id PK
        varchar name
        int sets
        int reps
        decimal weight
        bigint workout_log_id FK
    }
```

## Features

- User registration
- User login
- JWT authentication
- Password encryption with BCrypt
- Protected APIs
- Workout CRUD
- Layered architecture
- RESTful API design
- Global exception handling
- DTO pattern
- Docker support
- Integration testing

## API Endpoints

### Auth

#### Register

```http
POST /auth/register
Content-Type: application/json
```

```json
{
  "username": "ricky",
  "email": "ricky@example.com",
  "password": "password123"
}
```

#### Login

```http
POST /auth/login
Content-Type: application/json
```

```json
{
  "usernameOrEmail": "ricky",
  "password": "password123"
}
```

Example response:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "tokenType": "Bearer",
  "user": {
    "id": 1,
    "username": "ricky",
    "email": "ricky@example.com"
  }
}
```

### User

```http
GET /user/me
Authorization: Bearer <jwt-token>
```

### Workouts

All workout endpoints require authentication:

```http
Authorization: Bearer <jwt-token>
```

#### Create Workout

```http
POST /workouts
Content-Type: application/json
Authorization: Bearer <jwt-token>
```

```json
{
  "date": "2026-07-02",
  "type": "chest",
  "exercises": [
    {
      "name": "Bench Press",
      "sets": 4,
      "reps": 8,
      "weight": 80.0
    },
    {
      "name": "Incline Dumbbell Press",
      "sets": 3,
      "reps": 10,
      "weight": 24.0
    }
  ]
}
```

#### Workout CRUD

```http
GET /workouts
GET /workouts/{id}
PUT /workouts/{id}
DELETE /workouts/{id}
```

## Run Locally

Clone the repository:

```bash
git clone https://github.com/<your-username>/fitness-backend-system.git
cd fitness-backend-system
```

Start MySQL with Docker Compose:

```bash
docker compose up -d
```

Run tests:

```bash
mvn test
```

Run the backend:

```bash
mvn spring-boot:run
```

The API starts on:

```text
http://localhost:8080
```

For production-like local usage, set a strong JWT secret:

```powershell
$env:JWT_SECRET="replace-with-a-long-random-secret-at-least-32-characters"
```

## Testing

The test suite uses JUnit 5, Spring Boot Test, and H2 in MySQL compatibility mode.

Covered flows include:

- User registration and JWT response
- Duplicate username conflict handling
- Protected profile access
- Authenticated workout create, update, list, and delete flow

Run the test suite:

```bash
mvn test
```

## Roadmap

### Completed

- JWT Authentication
- Spring Security
- Workout CRUD
- Docker Compose
- Integration Testing

### In Progress

- Swagger / OpenAPI
- Validation Enhancement
- API Documentation

### Planned

- Refresh Token
- Role-Based Authorization
- Redis Cache
- GitHub Actions CI
- Cloud Deployment
- Monitoring
- Rate Limiting

## Why This Project

This project was built to demonstrate backend development skills commonly expected in software engineering roles: API design, authentication, security, persistence, testing, environment setup, and clean project organization.

It focuses on realistic backend concerns rather than only basic CRUD operations, making it suitable as a resume and portfolio project for Java backend development.

## Author

Ricky
