# Day 28 - Spring Data JPA and AI-Assisted Development

**Date:** 17.12.2026

## Topics Covered

### Spring Data JPA
- Repositories and query methods
- Pagination and sorting
- Entity relationships
- `@Transactional`
- Schema generation

### AI Integration
- Generating controllers, DTOs and repository methods with Copilot
- Reviewing AI-generated code for REST design violations and missing validations

## What I Learned

### 1. Repositories

Spring Data JPA provides repository interfaces so common database operations do not need to be written manually. Extending `JpaRepository<Entity, ID>` provides methods such as `save()`, `findById()`, `findAll()` and `deleteById()`.

Query methods can be derived from method names. For example, `findByDepartment` creates a query based on the department field.

### 2. Pagination and Sorting

Pagination retrieves records in smaller pages instead of loading the complete table. Sorting arranges the result using a selected field and direction.

- `Pageable` contains page number, page size and sort information.
- `Page<T>` contains the records and page details.
- `Sort` defines ascending or descending order.

Example:

```java
PageRequest.of(0, 5, Sort.by("name").ascending());
```

The page number starts from zero.

### 3. Entity Relationships

JPA annotations represent relationships between database entities.

- `@OneToOne`: one record is related to one record.
- `@OneToMany`: one record is related to multiple records.
- `@ManyToOne`: many records are related to one record.
- `@ManyToMany`: multiple records are related to multiple records.

In this practical example, many students can be associated with one course using `@ManyToOne`.

### 4. Transactions

`@Transactional` defines a transaction boundary around a method or class. It helps ensure that a group of database operations is handled as one unit. By default, Spring rolls back a transaction for unchecked exceptions that escape the transactional method.

### 5. Schema Generation

For development, Hibernate can create or update database tables based on entity classes. The setting `spring.jpa.hibernate.ddl-auto=update` updates the schema when the application starts.

For production applications, use a database migration tool and review schema changes rather than relying on automatic updates.

### 6. AI Integration

AI coding assistants such as GitHub Copilot can help draft controllers, DTOs and repository methods. Generated code should be reviewed before use.

Example prompt:

"Create a Spring Data JPA repository for a Student entity. Add a derived query to find students by department and a paginated query sorted by student name. Explain the required imports."

Review checklist:

1. Do entity field names match the repository method names?
2. Are request DTO fields validated?
3. Are GET, POST, PUT, PATCH and DELETE used correctly?
4. Is business logic placed in the service layer instead of the controller?
5. Are entity relationships and foreign keys correct?
6. Are DTOs used instead of exposing JPA entities directly?
7. Are transaction boundaries appropriate?
8. Does the generated code compile and pass tests?

## Practical Files

- `Course.java` - Course entity.
- `Student.java` - Student entity with a many-to-one relationship to Course.
- `StudentRepository.java` - Derived query methods and pagination.
- `StudentService.java` - Transactional service method with pagination and sorting.
- `application.properties` - Development database and schema-generation settings.

## How to Run

These files are a Spring Boot JPA example. Add Spring Data JPA and the MySQL driver dependencies to the project, configure the database connection, and run the Spring Boot application.

The Java files use the package `daily.day28`. Keep the files in the matching package directory in a Spring Boot project.

## Conclusion

I learned how Spring Data JPA simplifies database operations through repositories, how pagination and sorting work, how entity relationships are mapped, and how transactions manage database changes. I also learned to review AI-generated code for correctness, validation and REST design.
