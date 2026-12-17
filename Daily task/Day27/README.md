# Day 27 - Spring Data JPA and AI Integration

## Topics Covered

### Spring Data JPA
- Repositories and query methods
- Pagination and sorting
- Entity relationships
- `@Transactional`
- Schema generation

### AI Integration
- Generating controllers, DTOs and repository methods with Copilot or another AI coding assistant
- Reviewing AI output for REST design violations and missing validations

## What I Learned

### Repositories

Spring Data JPA reduces boilerplate database code. An interface can extend `JpaRepository<Entity, ID>` to get common CRUD operations.

Query methods can be created from method names, for example:

```java
List<Student> findByDepartment(String department);
boolean existsByEmail(String email);
```

### Pagination and Sorting

Pagination avoids loading every matching row at once. `Pageable` describes the page number and size, while `Sort` describes the sort order.

```java
Page<Student> findByDepartment(String department, Pageable pageable);
```

Example usage:

```java
PageRequest.of(0, 10, Sort.by("name").ascending());
```

### Entity Relationships

JPA maps relationships between entities:
- `@OneToOne`: one entity is associated with one other entity.
- `@OneToMany`: one entity is associated with many entities.
- `@ManyToOne`: many entities are associated with one entity.
- `@ManyToMany`: many entities are associated with many entities.

The owning side and fetch strategy should be chosen carefully. Avoid returning bidirectional entities directly from REST controllers because this can cause recursive JSON serialization; use DTOs.

### Transactions and Schema Generation

`@Transactional` defines a transaction boundary. If an unchecked exception escapes a transactional method, Spring normally rolls back the transaction.

For learning, Hibernate can generate or update a schema using `spring.jpa.hibernate.ddl-auto`. In production, database migration tools are generally safer than automatic schema updates.

### Using AI Coding Assistants

AI can help draft controller methods, DTOs and repository query methods. Generated code must be reviewed and tested.

Example prompt:

"Create a Spring Data JPA repository method to find students by department with pagination and sorting. Explain the method name and required imports."

Review checklist:
1. Does the method match the entity field names?
2. Are request fields validated?
3. Are the correct HTTP methods and status codes used?
4. Is business logic kept out of the controller?
5. Are database relationships and transaction boundaries correct?
6. Are errors handled and sensitive fields excluded from responses?
7. Does the code compile and pass tests?

## Practical File

- `StudentRepository.java` demonstrates derived query methods and a paginated query.
- `Student.java` demonstrates a basic entity relationship.

## Conclusion

I learned how Spring Data JPA simplifies database access, how pagination and relationships work, and why AI-generated code must be reviewed for correctness and API design.
