# Exercise 1 – Singleton Pattern

## Problem Statement
Ensure a class has only one instance and provide a global point of access to it. This is essential for shared resources like configuration managers, thread pools, or database connection pools.

## Approaches Implemented

| Approach | Thread-Safe | Lazy | Reflection-Safe | Serialization-Safe |
|---|---|---|---|---|
| Eager Initialization | ✅ | ❌ | ❌ | ❌ |
| Lazy (Double-Checked Locking) | ✅ | ✅ | ❌ | ❌ |
| Enum Singleton | ✅ | ✅ | ✅ | ✅ |

## Key Classes
- `EagerSingleton` – instance created at class load time via static field
- `LazySingleton` – uses `volatile` + double-checked locking for thread safety
- `EnumSingleton` – JVM guarantees; best practice per Effective Java Item 89

## How to Run
```bash
cd Week1_EngineeringConcepts/DesignPatterns
mvn compile exec:java -Dexec.mainClass="com.cognizant.dn5.singleton.SingletonDemo" -pl .
```

## How to Test
```bash
mvn test -Dtest=SingletonTest
```
