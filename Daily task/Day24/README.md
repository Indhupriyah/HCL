# Day 24 - REST Design Principles

## Topics Covered

- HTTP method semantics: GET, POST, PUT, PATCH and DELETE
- HTTP status code groups: 2xx, 4xx and 5xx
- Resource naming conventions
- Idempotency
- Statelessness

## What I Learned

REST APIs expose resources through URLs. Resource names should generally be nouns and use consistent plural naming.

Example resource URL:

`/api/students`

### HTTP Methods

| Method | Purpose | Typical success status |
|---|---|---|
| GET | Read a resource | 200 OK |
| POST | Create a resource | 201 Created |
| PUT | Replace a resource | 200 OK or 204 No Content |
| PATCH | Partially update a resource | 200 OK or 204 No Content |
| DELETE | Delete a resource | 204 No Content |

### Status Code Groups

- **2xx:** The request was successfully processed.
- **4xx:** The request has a client-side problem, such as invalid input or a missing resource.
- **5xx:** The server failed to process a seemingly valid request.

Common examples are 200, 201, 204, 400, 401, 403, 404, 409 and 500.

### Resource Naming

Prefer:
- `GET /api/students`
- `GET /api/students/10`
- `GET /api/students?department=CSE`

Avoid action-style paths such as `/getStudents` when a resource URL and HTTP method communicate the operation.

### Idempotency

An operation is idempotent when repeating the same request has the same intended effect as making it once.

GET, PUT and DELETE are defined as idempotent methods. POST is not generally idempotent. PATCH is not guaranteed to be idempotent; it depends on the patch operation.

### Statelessness

Each request should contain the information needed to process it. The server should not depend on hidden conversational state from an earlier request. Authentication tokens can be sent with each request.

## Practical Exercise

For a student API, decide the method and status code for these actions:

1. List all students.
2. Create a student.
3. Replace student 10.
4. Change only student 10's department.
5. Delete student 10.
6. Request a student ID that does not exist.

## Conclusion

I learned how to choose HTTP methods and status codes correctly and how resource naming, idempotency and statelessness make APIs predictable.
