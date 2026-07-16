# Exercise 1 – SLF4J Logging: Error, Warning, and Info Levels

## Problem Statement
Demonstrate structured logging using SLF4J API with Logback as the implementation. Show all log levels with parameterized logging best practices.

## Logging Levels (Low → High Severity)

| Level | When to Use |
|---|---|
| `TRACE` | Very fine-grained debug info (method entry/exit) |
| `DEBUG` | Diagnostic info useful during development |
| `INFO` | Significant business events (transaction completed) |
| `WARN` | Unexpected but recoverable situations |
| `ERROR` | Errors that need immediate attention |

## Key Best Practices Demonstrated
- **Parameterized logging**: `log.info("Value: {}", value)` instead of string concatenation
- **Exception logging**: `log.error("msg", e)` preserves full stack trace
- **Logger per class**: `LoggerFactory.getLogger(ClassName.class)`
- **Logback configuration**: `logback.xml` with console + rolling file appenders

## How to Run
```bash
mvn compile exec:java -Dexec.mainClass="com.cognizant.dn5.logging.LoggingDemo"
```

Logs will appear on console and in `logs/application.log`.
