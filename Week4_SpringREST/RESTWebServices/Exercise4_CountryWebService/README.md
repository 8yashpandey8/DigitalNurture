# Exercise 4 – Country Web Service (Full CRUD)

## REST Endpoints

| Method | URL | Description |
|---|---|---|
| GET | `/api/countries` | List all countries |
| GET | `/api/countries/{id}` | Get by ID |
| GET | `/api/countries/code/{code}` | Get by country code |
| POST | `/api/countries` | Create new country |
| PUT | `/api/countries/{id}` | Full update |
| DELETE | `/api/countries/{id}` | Delete |

## How to Test with curl
```bash
# Get all
curl http://localhost:8080/api/countries

# Get by code
curl http://localhost:8080/api/countries/code/IND

# Create
curl -X POST http://localhost:8080/api/countries \
  -H "Content-Type: application/json" \
  -d '{"code":"FRA","name":"France","capital":"Paris","population":68000000}'

# Update
curl -X PUT http://localhost:8080/api/countries/1 \
  -H "Content-Type: application/json" \
  -d '{"code":"IND","name":"Republic of India","capital":"New Delhi","population":1400000000}'

# Delete
curl -X DELETE http://localhost:8080/api/countries/4
```
