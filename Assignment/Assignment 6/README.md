# Assignment 6 — Spring Core, Spring Boot, and REST

## Student Management REST API

A Spring Boot application that manages student records using REST APIs, Spring Data JPA and MySQL.

## Technologies

- Java 17
- Spring Boot 3.4.1
- Spring Web
- Spring Data JPA
- MySQL
- Bean Validation
- Springdoc OpenAPI / Swagger UI
- Maven

## Project structure

```text
src/main/java/com/hcl/student/
├── StudentApplication.java
├── config/
│   └── OpenApiConfig.java
├── controller/
│   └── StudentController.java
├── dto/
│   ├── StudentRequest.java
│   ├── StudentPatchRequest.java
│   └── StudentResponse.java
├── entity/
│   └── Student.java
├── exception/
│   ├── ApiError.java
│   ├── GlobalExceptionHandler.java
│   └── StudentNotFoundException.java
├── repository/
│   └── StudentRepository.java
└── service/
    └── StudentService.java
```

## Layer responsibilities

- **Controller:** Receives HTTP requests and returns HTTP responses.
- **Service:** Contains student-management business logic.
- **Repository:** Uses Spring Data JPA to access the database.
- **Entity:** Maps the Student class to the students database table.
- **DTO:** Controls the data accepted from and returned to API clients.
- **Exception:** Provides consistent error responses.
- **Config:** Defines OpenAPI documentation details.

## Database setup

1. Install and start MySQL.
2. The application uses the database name `student_db`. The JDBC URL creates the database if it does not exist.
3. Update the default username and password in `src/main/resources/application.properties`, or set the environment variables `DB_URL`, `DB_USERNAME` and `DB_PASSWORD`.
4. Hibernate creates or updates the `students` table when the application starts.

Do not use the example default password in a production environment.

## Run the application

From the Assignment 6 folder:

```bash
mvn spring-boot:run
```

The API runs at `http://localhost:8080`.

## REST endpoints

Base URL: `http://localhost:8080/api/students`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get one student |
| POST | `/api/students` | Create a student |
| PUT | `/api/students/{id}` | Replace all editable fields |
| PATCH | `/api/students/{id}` | Update selected fields |
| DELETE | `/api/students/{id}` | Delete a student |

## Sample POST request

```json
{
  "name": "Aarav Kumar",
  "email": "aarav@example.com",
  "department": "Computer Science"
}
```

## Sample response

```json
{
  "id": 1,
  "name": "Aarav Kumar",
  "email": "aarav@example.com",
  "department": "Computer Science"
}
```

## Sample PATCH request

```json
{
  "department": "Information Science"
}
```

Only the supplied fields are updated. Send at least one field.

## Validation and error handling

- Name and department cannot be blank when creating or replacing a student.
- Email must be valid and unique.
- Bean Validation annotations are checked through `@Valid`.
- `@RestControllerAdvice` handles validation errors, missing students, duplicate emails and invalid patch requests.
- Error responses include a timestamp, HTTP status, message and field-level validation errors when applicable.

## OpenAPI documentation

Start the application and open:

- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- OpenAPI JSON: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

Swagger UI displays the available endpoints, parameters, request bodies and response schemas.

## HTTP status codes

- `200 OK`: Successful read or update.
- `201 Created`: Student created.
- `204 No Content`: Student deleted.
- `400 Bad Request`: Invalid input.
- `404 Not Found`: Student ID does not exist.
- `409 Conflict`: Email is already registered.
