# Exercise 3 – Hello World REST Endpoint

## Endpoints
- `GET /api/hello` → Returns JSON `{"message": "Hello World", "timestamp": "...", "status": "success"}`
- `GET /api/hello/{name}` → Returns personalized greeting

## How to Test
```bash
curl http://localhost:8080/api/hello
curl http://localhost:8080/api/hello/Cognizant
```
