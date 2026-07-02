# Fitness Management System

Production-style Spring Boot REST API backend for authentication and workout tracking.
## Overview

Fitness Management System is a production-style backend project
designed to simulate how a real fitness platform works.

The goal of this project is not only to implement CRUD APIs,
but also to practice scalable backend architecture,
authentication, testing,
and production-ready development workflow.

This project follows industry best practices
used in modern Spring Boot applications.
## Tech Stack

- Java 17+
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- MySQL
- Maven
- Docker Compose

## Architecture

```mermaid
flowchart TD
    Client["Client / API Consumer"] --> Controller["Controller Layer"]
    Controller --> Service["Service Layer"]
    Service --> Repository["Repository Layer"]
    Repository --> Database[("MySQL Database")]
    Security["JWT Authentication Filter"] --> Controller
    Service --> SecurityService["JWT + BCrypt Services"]
```

```text
src/main/java/com/fitness/management
├── config        # Security and global exception handling
├── controller    # REST API endpoints
├── dto           # Request and response models
├── exception     # Domain exceptions
├── model         # JPA entities
├── repository    # Spring Data JPA repositories
├── security      # JWT generation and request filtering
└── service       # Business logic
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

## Run Locally

Start MySQL:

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

The service starts on `http://localhost:8080`.

For production-like usage, set a strong JWT secret:

```powershell
$env:JWT_SECRET="replace-with-a-long-random-secret-at-least-32-characters"
```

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

Example auth response:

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

### Workout

Protected workout endpoints require:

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

#### Other Workout APIs

- `GET /workouts`
- `GET /workouts/{id}`
- `PUT /workouts/{id}`
- `DELETE /workouts/{id}`

## Testing

The test suite uses H2 in MySQL compatibility mode and covers:

- User registration and JWT response
- Duplicate username conflict handling
- Protected profile access
- Authenticated workout create, update, list, and delete flow
