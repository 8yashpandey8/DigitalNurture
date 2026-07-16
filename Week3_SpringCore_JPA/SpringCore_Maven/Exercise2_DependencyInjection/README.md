# Exercise 2 – Dependency Injection

## Problem Statement
Demonstrate Spring's two primary DI mechanisms: Constructor Injection and Setter Injection.

## Comparison

| Aspect | Constructor Injection | Setter Injection |
|---|---|---|
| Dependency required? | Yes (enforced) | Optional (@Autowired) |
| Immutability | Yes (final field) | No |
| Testability | Easier (new in tests) | Needs setters in tests |
| Circular deps | Harder to create | Can work around them |
| **Recommendation** | **Preferred** | Use only when needed |

## How to Run
```bash
mvn spring-boot:run
```
