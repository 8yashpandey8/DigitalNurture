# Exercise 1 – Basic Spring Application

## Problem Statement
Create a Spring Boot 3.x application that bootstraps the IoC container, defines a simple service bean, and retrieves it from the ApplicationContext.

## Key Concepts
- `@SpringBootApplication` – enables component scan, auto-configuration, Spring configuration
- `@Service` – marks class as a Spring-managed bean
- `ApplicationContext` – the Spring IoC container
- `ctx.getBean()` – retrieve beans from the container

## How to Run
```bash
mvn spring-boot:run
```

## How to Test
```bash
mvn test
```
