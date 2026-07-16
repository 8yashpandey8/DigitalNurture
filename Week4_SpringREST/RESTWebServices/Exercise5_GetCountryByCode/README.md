# Exercise 5 – Get Country by Code

## Endpoint
`GET /api/countries/code/{code}`

## Exception Handling
- `CountryNotFoundException` thrown when code not found
- `@ResponseStatus(HttpStatus.NOT_FOUND)` on exception class
- `GlobalExceptionHandler` (`@RestControllerAdvice`) returns structured JSON error:
```json
{
  "error": "NOT_FOUND",
  "message": "Country not found with code: XYZ",
  "timestamp": "2025-01-01T10:00:00"
}
```

## How to Test
```bash
curl http://localhost:8080/api/countries/code/IND
curl http://localhost:8080/api/countries/code/INVALID
```
