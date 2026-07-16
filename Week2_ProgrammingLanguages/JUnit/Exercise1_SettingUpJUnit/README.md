# Exercise 1 – Setting Up JUnit 5

## Problem Statement
Set up a Maven project with JUnit 5 (JUnit Jupiter) and write a first passing test to verify the setup.

## Setup
- JUnit Jupiter `5.10.2` added as `test`-scoped dependency
- Maven Surefire Plugin `3.2.5` configured to discover JUnit 5 tests
- No extra runner needed (JUnit Platform is included transitively)

## Key Annotations
- `@Test` – marks a method as a test
- `@DisplayName` – human-readable test name
- `Assertions.*` – `assertEquals`, `assertTrue`, etc.

## How to Run
```bash
mvn test -Dtest=CalculatorTest
```
