# Day 34 - Coding Standards and Code Coverage

**Date:** 24.12.2026

## Topics Covered
- Java coding conventions and naming standards
- Project and folder structure conventions
- Consistent exception-handling patterns
- Logging practices awareness
- Code readability and consistency guidelines
- Code coverage concepts
- JaCoCo setup and reports
- Interpreting coverage metrics
- Coverage versus quality

## 1. Coding Standards
Coding standards are shared rules that help developers write consistent code.

### Naming
- Classes and interfaces: `PascalCase`, for example `StudentService`.
- Methods and variables: `camelCase`, for example `findStudentById`.
- Constants: uppercase with underscores, for example `MAX_RETRY_COUNT`.
- Package names: lowercase, for example `com.example.student`.

### Project Structure
Keep related responsibilities together. A Spring Boot project commonly separates controller, service, repository, entity, DTO, configuration, and exception packages.

### Exception Handling and Logging
- Handle expected exceptions at an appropriate layer.
- Return meaningful API error responses.
- Do not silently ignore exceptions.
- Use a logging framework instead of scattered console prints in application code.
- Never log passwords, tokens, or other secrets.

## 2. Code Coverage
Code coverage measures which parts of source code are executed by tests. Common metrics include:
- Line coverage: percentage of executable lines run by tests.
- Branch coverage: percentage of decision outcomes exercised.
- Instruction coverage: percentage of bytecode instructions executed.
- Method coverage: percentage of methods called.

## 3. JaCoCo
JaCoCo is a Java code coverage tool. It instruments test execution and generates coverage reports. A report helps identify code that tests did not exercise.

### Maven Setup
Add the JaCoCo Maven plugin to the build configuration. The example configuration is included in `pom.xml`.

Typical commands:
- `mvn clean test`: runs tests.
- `mvn jacoco:report`: generates the report.
- Open `target/site/jacoco/index.html` to review the report.

## 4. Coverage Versus Quality
High coverage does not automatically mean high-quality tests. Tests may execute lines without checking meaningful behavior. Good tests verify expected results, edge cases, and failure paths.

## 5. Practical Exercise
1. Apply consistent Java naming and formatting.
2. Add unit tests for normal and edge-case behavior.
3. Configure JaCoCo in Maven.
4. Run the tests and generate a coverage report.
5. Find uncovered lines and branches.
6. Add meaningful tests for important missing cases.
7. Review whether assertions verify behavior rather than merely executing code.

## Conclusion
I learned common Java coding standards, the purpose and metrics of code coverage, how JaCoCo generates reports, and why coverage must be interpreted alongside test quality.
