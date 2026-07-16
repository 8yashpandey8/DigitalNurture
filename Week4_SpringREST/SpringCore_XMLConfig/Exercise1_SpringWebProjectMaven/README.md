# Exercise 1 – Spring Web Project via Maven

## Problem Statement
Set up a Spring Boot 3.x web project skeleton using Maven with embedded Tomcat.

## Structure
- `spring-boot-starter-web` brings in: Spring MVC, Jackson (JSON), Embedded Tomcat
- `@SpringBootApplication` = `@Configuration` + `@EnableAutoConfiguration` + `@ComponentScan`

## How to Run
```bash
mvn spring-boot:run
# Visit: http://localhost:8080
```
