# Day 33 - Integration Testing and Clean Code Practices

**Date:** 23.12.2026

## Topics Covered
- Integration testing with `@SpringBootTest`
- Testcontainers basics
- MockMvc for API testing
- Clean code fundamentals
- Separation of concerns and meaningful naming
- Avoiding magic values
- Defensive coding basics
- Writing readable and testable code

## 1. Integration Testing
Integration testing checks whether multiple parts of an application work together. A Spring Boot integration test can load the application context using `@SpringBootTest`.

## 2. MockMvc
MockMvc sends simulated HTTP requests to Spring MVC controllers without starting a real web server. It can test endpoint status codes, response content, and request handling.

## 3. Testcontainers
Testcontainers starts disposable services, such as a MySQL database, in containers for tests. It helps test against a real database engine instead of relying only on an in-memory substitute. Docker must be available.

## 4. Clean Code Fundamentals
- Meaningful names: use names that explain purpose, such as `findStudentById`.
- Separation of concerns: keep controller, service, and repository responsibilities separate.
- Avoid magic values: use named constants or configuration instead of unexplained literals.
- Defensive coding: validate inputs and handle expected failure cases.
- Readability: keep methods focused and avoid unnecessary complexity.
- Testability: use dependency injection and avoid tightly coupled classes.

## 5. Practical Exercise
1. Create an integration test for a Spring Boot REST endpoint.
2. Use MockMvc to send a GET request and check the HTTP response.
3. Configure a Testcontainers database for repository tests.
4. Refactor a long method into smaller methods with clear responsibilities.
5. Replace unexplained literals with named constants.
6. Validate inputs and test error cases.

## 6. Key Learning
- Unit tests isolate one class; integration tests check collaboration between components.
- MockMvc tests MVC request handling without a running server.
- Testcontainers can provide realistic disposable infrastructure.
- Clean code improves maintainability and makes defects easier to find.

## Conclusion
I learned the purpose of Spring Boot integration testing, how MockMvc and Testcontainers support testing, and how clean-code practices improve readability, maintainability, and testability.
