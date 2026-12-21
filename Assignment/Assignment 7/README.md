# Assignment 7 - Spring Security and JWT

## Objective
Implement token-based authentication and role-based authorization in a Spring Boot REST API, explain the request flow, and review common security weaknesses.

## Questions
1. Draw and explain the login-to-protected-request flow for a token-based application.
2. Configure one public endpoint and at least two protected endpoints.
3. Implement role-based authorization for ADMIN and STUDENT.
4. Explain token expiry, signature validation and refresh-token risks.
5. Review a sample security configuration and list at least five weaknesses or missing controls.

## Project Structure

- `src/main/java/com/hcl/assignment7/config/SecurityConfig.java` - HTTP security rules and test users.
- `src/main/java/com/hcl/assignment7/controller/AuthController.java` - Login and public/protected endpoints.
- `src/main/java/com/hcl/assignment7/dto/LoginRequest.java` - Login request body.
- `src/main/java/com/hcl/assignment7/security/JwtService.java` - JWT generation and validation.
- `src/main/java/com/hcl/assignment7/security/JwtAuthenticationFilter.java` - Bearer token filter.
- `src/main/resources/application.properties` - JWT configuration.
- `Question1_Flow.md` to `Question5_SecurityReview.md` - Written answers.

## Requirements
- Java 17 or later
- Maven
- Spring Boot 3
- Spring Security
- JJWT 0.12.6

## Run the Project

1. Set a strong Base64-encoded JWT secret in the environment variable `JWT_SECRET`. Do not commit real secrets.
2. From this folder, run:

```bash
mvn spring-boot:run
```

3. The sample accounts are for local assignment testing only:
   - STUDENT: username `student`, password `student123`
   - ADMIN: username `admin`, password `admin123`

## Endpoint Test Evidence

Use curl or Postman. Replace the token placeholders with the access token returned by login.

### Public endpoint

```bash
curl -i http://localhost:8080/api/public
```

Expected: `200 OK`.

### Login as STUDENT

```bash
curl -i -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"student","password":"student123"}'
```

Expected: `200 OK` and a JSON access token.

### Protected STUDENT endpoint

```bash
curl -i http://localhost:8080/api/student/profile \
  -H "Authorization: Bearer STUDENT_ACCESS_TOKEN"
```

Expected: `200 OK`.

### ADMIN endpoint with STUDENT token

```bash
curl -i http://localhost:8080/api/admin/dashboard \
  -H "Authorization: Bearer STUDENT_ACCESS_TOKEN"
```

Expected: `403 Forbidden`.

### ADMIN endpoint with ADMIN token

Login with the admin test account and use its token:

```bash
curl -i http://localhost:8080/api/admin/dashboard \
  -H "Authorization: Bearer ADMIN_ACCESS_TOKEN"
```

Expected: `200 OK`.

### Protected endpoint without token

```bash
curl -i http://localhost:8080/api/student/profile
```

Expected: `401 Unauthorized`.

These are expected results, not captured execution evidence. Run the application and save actual Postman/curl responses or screenshots before submitting.

## Security Notes
- The in-memory users and passwords are test credentials only.
- Use HTTPS outside local development.
- Keep JWT signing secrets outside source control.
- The example implements access tokens only. Refresh-token persistence, rotation and revocation need a separate secure implementation.
- This educational project does not replace a production security review.
