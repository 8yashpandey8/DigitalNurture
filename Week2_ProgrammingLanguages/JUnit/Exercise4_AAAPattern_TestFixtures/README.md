# Exercise 4 – AAA Pattern & Test Fixtures

## Pattern: Arrange-Act-Assert (AAA)
Each test is structured in three clear phases:
- **Arrange**: Set up the test data and collaborators
- **Act**: Call the method under test
- **Assert**: Verify the outcome

## Fixtures

| Annotation | Runs | Purpose |
|---|---|---|
| `@BeforeAll` | Once before all tests in class | Expensive one-time setup |
| `@BeforeEach` | Before each test | Reset shared state (fresh cart) |
| `@AfterEach` | After each test | Cleanup (clear cart) |
| `@AfterAll` | Once after all tests | Release resources |

## How to Run
```bash
mvn test -Dtest=ShoppingCartTest
```
