# Exercise 4 – Maven Multi-Module Project Setup

## Project Structure
```
maven-multimodule-parent/
├── pom.xml              # Parent POM (packaging=pom)
├── common/
│   └── pom.xml          # Common module (shared utilities)
└── service/
    └── pom.xml          # Service module (depends on common)
```

## Key POM Concepts

| Element | Purpose |
|---|---|
| `<packaging>pom</packaging>` | Marks parent as aggregator/POM-only |
| `<modules>` | Lists child modules to build together |
| `<dependencyManagement>` | Centralizes version declarations |
| `<pluginManagement>` | Centralizes plugin config |
| `<parent>` in child | Inherits config from parent |

## How to Build All Modules
```bash
mvn clean install
```

## Maven Lifecycle Phases
`validate` → `compile` → `test` → `package` → `verify` → `install` → `deploy`
