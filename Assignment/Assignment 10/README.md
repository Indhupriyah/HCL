# Assignment 10 — SOLID and Design Patterns

## Objective
Demonstrate the Single Responsibility Principle (SRP), Strategy pattern, dependency inversion through constructor injection, and appropriate use cases for Factory, Adapter, Repository, and Builder patterns.

## Technologies
- Java 21
- Spring Boot 3.4.5
- Maven

## 1. Single Responsibility Principle

### Problem: one class has multiple responsibilities
An initial `OrderManager` might validate an order, save it to a database, and send an email. These are three reasons for the class to change:
- Validation rules may change.
- Database technology or persistence rules may change.
- Email provider or message format may change.

This violates SRP: a class should have one responsibility and one main reason to change.

### Refactoring
The responsibilities are separated:
- `OrderValidator` validates order data.
- `OrderRepository` defines persistence operations.
- `EmailNotificationService` defines notification behavior.
- `OrderApplicationService` coordinates the use case.

The application service depends on interfaces for persistence and notification, not on concrete implementations.

## 2. Strategy pattern

`ShippingCostStrategy` is the strategy interface. `StandardShippingStrategy` and `ExpressShippingStrategy` implement different shipping-cost algorithms. `ShippingService` uses the interface and can work with either strategy.

Example:
~~~java
ShippingService standard = new ShippingService(new StandardShippingStrategy());
ShippingService express = new ShippingService(new ExpressShippingStrategy());

standard.calculate(2.0); // standard rate
express.calculate(2.0);  // express rate
~~~

The algorithm can be changed without changing the service's calculation method.

## 3. Constructor injection and dependency inversion

`OrderApplicationService` receives `OrderRepository` and `NotificationSender` through its constructor. The service depends on abstractions. Spring provides the concrete implementations through `ApplicationConfig`.

Constructor injection makes dependencies explicit and makes the class easier to test with mock or in-memory implementations.

## 4. Design-pattern use cases

| Pattern | Appropriate use case | Example |
|---|---|---|
| Factory | Centralize object creation when the concrete type depends on input/configuration. | A notification factory selects Email or SMS sender based on channel. |
| Adapter | Integrate an incompatible third-party interface with the application's expected interface. | Adapt a vendor payment SDK to the application's PaymentGateway interface. |
| Repository | Isolate domain/application logic from data-storage details. | StudentRepository exposes save/find methods while hiding SQL/JPA. |
| Builder | Construct an object with many optional fields in a readable, validated way. | Build a report request with date range, filters, sorting, and page size. |

Simple sketches and relationships are in [design-sketches.md](design-sketches.md).

## 5. Why not add patterns everywhere?

A pattern is useful when it solves a real design problem such as changing algorithms, isolating external systems, or simplifying complex object creation. Adding abstractions for a one-off, stable operation can create extra interfaces, classes, indirection, and maintenance work. The result may be harder to understand than a straightforward implementation. Choose the simplest design that meets current requirements, and introduce a pattern when a real variation or complexity justifies it.

## Run
From this directory:

~~~bash
mvn spring-boot:run
~~~

The application runs a small demonstration in the console. The source code is under `src/main/java/com/example/solidpatterns`.
