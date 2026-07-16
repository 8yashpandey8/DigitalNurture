# Exercise 6 – JWT Authentication Service

## Problem Statement
Implement a Spring Boot 3.x REST API with JWT-based authentication. Users must login to receive a token, which is then required for protected endpoints.

## Flow
1. `POST /api/auth/login` with credentials → receive JWT token
2. Include token in `Authorization: Bearer <token>` header
3. Access `GET /api/protected` endpoint

## Test Credentials
| Username | Password | Role |
|---|---|---|
| admin | admin123 | ADMIN |
| user | user123 | USER |

## How to Run
```bash
mvn spring-boot:run
# Runs on port 8081
```

## How to Test
```bash
# Step 1: Login
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'

# Step 2: Use token (replace TOKEN with the value from step 1)
curl http://localhost:8081/api/protected \
  -H "Authorization: Bearer TOKEN"
```

## Security Configuration
- Stateless session (JWT, no server-side session)
- `JwtFilter` intercepts every request to validate token
- BCrypt password encoding
- Whitelist: `/api/auth/**` (login endpoint)
