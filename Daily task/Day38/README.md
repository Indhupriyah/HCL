# Day 38 - Design Patterns and SOLID

**Date:** 30.12.2026

## Topics Covered
- SOLID principles with Java examples
- Repository, Factory, Singleton, Adapter, Strategy, and Builder patterns
- When to use each pattern in a Spring application

## 1. SOLID Principles

1. **Single Responsibility Principle (SRP):** A class should have one responsibility and one main reason to change. Example: keep order validation, persistence, and notification in separate classes.
2. **Open/Closed Principle (OCP):** Software entities should be open for extension but closed for modification. Add a new payment implementation through an interface instead of editing stable checkout logic.
3. **Liskov Substitution Principle (LSP):** A subtype should be usable wherever its base type is expected without breaking correctness. Implementations must honor the interface's contract.
4. **Interface Segregation Principle (ISP):** Prefer small, focused interfaces over one large interface that forces classes to implement unused methods.
5. **Dependency Inversion Principle (DIP):** High-level logic should depend on abstractions, not concrete low-level classes. Use constructor injection to provide an interface implementation.

## 2. Key Design Patterns

| Pattern | What it does | Practical Spring example |
|---|---|---|
| Repository | Separates data access from business logic | `StudentRepository` hides database operations |
| Factory | Centralizes object creation/selection | Select an email or SMS notification sender |
| Singleton | Ensures one shared instance | Spring singleton-scoped beans (default scope) |
| Adapter | Converts one interface into another | Wrap a third-party payment SDK behind `PaymentGateway` |
| Strategy | Makes algorithms interchangeable | Choose standard or express shipping |
| Builder | Creates complex objects step by step | Build a request/configuration object with optional fields |

## 3. Practical Java Example
Open `Day38.java` for compact examples of all six patterns and demonstrations of the five SOLID principles. It uses nested classes and interfaces so it can be compiled as one Java file.

## 4. When Not to Use a Pattern
Do not add a pattern only because it appears in a design-pattern list. Unnecessary abstractions add more classes, interfaces, indirection, and maintenance cost. A simple method or class is often clearer when there is no real variation or complexity to manage. Introduce a pattern when it solves an actual problem.

## Run
With Java 21 installed:

```bash
javac Day38.java
java Day38
```

## Key Learning
SOLID principles guide maintainable object-oriented design. Design patterns provide reusable solutions to recurring problems, but they should be selected based on a real requirement rather than used automatically.
