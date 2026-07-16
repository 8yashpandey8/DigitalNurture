# Exercise 2 – Verifying Interactions with Mockito

## Concepts Covered
- `verify(mock, times(n))` – verify exact invocation count
- `verify(mock, never())` – verify method was NOT called
- `anyString()`, `eq(...)` – argument matchers
- `verifyNoMoreInteractions(mock)` – ensure no unexpected calls
- `ArgumentCaptor` – capture and assert on argument values

## How to Run
```bash
mvn test -Dtest=NotificationServiceVerifyTest
```
