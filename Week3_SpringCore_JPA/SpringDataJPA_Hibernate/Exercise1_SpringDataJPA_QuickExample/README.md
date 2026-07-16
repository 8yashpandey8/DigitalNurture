# Exercise 1 – Spring Data JPA Quick Example

## Problem Statement
Implement full CRUD operations for a `Country` entity using Spring Data JPA with H2 in-memory database.

## Architecture
`CountryService` → `CountryRepository` (JpaRepository) → H2 Database

## Features
- `JpaRepository` provides: `save`, `findById`, `findAll`, `deleteById` out of the box
- Custom query method: `findByCode`, `findByNameContainingIgnoreCase`
- JPQL query: `@Query` annotation for complex queries
- `@Transactional(readOnly = true)` for read operations

## How to Run
```bash
mvn spring-boot:run
# H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb)
```

## How to Test
```bash
mvn test
```
