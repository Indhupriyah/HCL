# Day 26 - Validation, Error Handling and API Documentation

## Topics Covered

### Validation and Error Handling
- Bean Validation
- `@Valid` and validation constraints
- Global exception handling using `@ControllerAdvice`
- Custom error responses
- Problem details

### API Documentation
- OpenAPI 3.0
- Swagger UI
- Generating, reading and validating API specifications

## What I Learned

### Bean Validation

Validation checks incoming data before business logic processes it. Common constraints include:

- `@NotBlank`: value must not be null or blank.
- `@NotNull`: value must not be null.
- `@Email`: value must have a valid email format.
- `@Size`: checks the length of a string or collection.
- `@Min` and `@Max`: check numeric limits.

Add the Spring Boot validation starter and place `@Valid` before a request DTO parameter in the controller.

### Global Exception Handling

Instead of repeating try/catch blocks in every controller, `@RestControllerAdvice` can handle exceptions centrally. A custom error response can include a timestamp, status, message and field-level validation errors.

HTTP status codes should describe the failure accurately, such as 400 for invalid input, 404 for a missing resource and 409 for a conflict.

Spring also supports RFC 9457 Problem Details responses through `ProblemDetail`.

### OpenAPI and Swagger

OpenAPI describes an HTTP API in a machine-readable format. Springdoc can generate an OpenAPI document from Spring MVC endpoints and annotations.

For a Spring Boot application using springdoc:
- Swagger UI: `/swagger-ui.html`
- OpenAPI JSON: `/v3/api-docs`

Review the generated specification to confirm endpoint paths, methods, request schemas, response schemas and status codes.

## Practical Files

- `StudentValidationRequest.java` contains validation constraints.
- `StudentApiExceptionHandler.java` demonstrates centralized validation error handling.
- `OpenApiConfiguration.java` defines API title, version and description.

## Conclusion

I learned how to validate request data, return consistent error responses and document REST endpoints using OpenAPI and Swagger UI.
