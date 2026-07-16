# Exercise 1 – Account & Loan Microservices

## Architecture

```
Client
  ↓
API Gateway (port 8080)        ←→ Eureka Server (port 8761)
  ├── /api/accounts/**  →  Account Service (port 8082)
  └── /api/loans/**     →  Loan Service (port 8083)
```

## Services

| Service         | Port | Purpose                          |
|-----------------|------|----------------------------------|
| eureka-server   | 8761 | Service registry & discovery     |
| api-gateway     | 8080 | Single entry point, routing      |
| account-service | 8082 | Account CRUD operations          |
| loan-service    | 8083 | Loan CRUD operations             |

## How to Run

### Start in order:

```bash
# 1. Eureka Server
cd eureka-server && mvn spring-boot:run

# 2. Account Service (new terminal)
cd account-service && mvn spring-boot:run

# 3. Loan Service (new terminal)
cd loan-service && mvn spring-boot:run

# 4. API Gateway (new terminal)
cd api-gateway && mvn spring-boot:run
```

### Test via API Gateway:

```bash
# All accounts
curl http://localhost:8080/api/accounts

# Specific account
curl http://localhost:8080/api/accounts/ACC-001

# Accounts by customer
curl http://localhost:8080/api/accounts/customer/CUST-101

# All loans
curl http://localhost:8080/api/loans

# Specific loan
curl http://localhost:8080/api/loans/LN-001

# Customer loans
curl http://localhost:8080/api/loans/customer/CUST-101
```

### Eureka Dashboard:
Open: http://localhost:8761

### Direct service access (bypassing gateway):

```bash
# Account service directly
curl http://localhost:8082/api/accounts

# Loan service directly
curl http://localhost:8083/api/loans
```

## Sample Data

### Accounts
| ID      | Customer  | Type    | Balance    | Status |
|---------|-----------|---------|------------|--------|
| ACC-001 | CUST-101  | SAVINGS | 50,000.00  | ACTIVE |
| ACC-002 | CUST-101  | CURRENT | 25,000.00  | ACTIVE |
| ACC-003 | CUST-102  | FD      | 100,000.00 | ACTIVE |

### Loans
| ID     | Customer | Type     | Amount      | Rate | Tenure | Status |
|--------|----------|----------|-------------|------|--------|--------|
| LN-001 | CUST-101 | HOME     | 25,00,000   | 8.5% | 240 mo | ACTIVE |
| LN-002 | CUST-101 | CAR      | 5,00,000    | 9.0% | 60 mo  | ACTIVE |
| LN-003 | CUST-102 | PERSONAL | 1,00,000    | 12%  | 24 mo  | ACTIVE |

## Key Technologies

- **Spring Boot 3.3.0**
- **Spring Cloud 2023.0.1**
- **Spring Cloud Netflix Eureka** – Service registry
- **Spring Cloud Gateway** – Reactive API gateway with load balancing
- **Java 17 Records** – Lightweight immutable DTOs
