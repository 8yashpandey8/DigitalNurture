# GenAI & GitHub Copilot Notes

My notes on using AI tools for development during the DN 5.0 program.

### Prompt Engineering Practice
I practiced a few techniques to get better code suggestions:

1. **Zero-Shot**: "Write a Java 17 record for a User entity."
2. **Few-Shot**: Gave it a JSON format example before asking for the next payload.

### Copilot Before & After
*Before:*
```java
// write a regex to validate an email address
```
*After:*
```java
public boolean isValidEmail(String email) {
    if (email == null) return false;
    return email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
}
```

*Self-Study Quiz: Completed.*
