# Question 3 - Role-Based Authorization

Two roles are used in this assignment:

- **STUDENT:** Can access student profile resources.
- **ADMIN:** Can access student resources and the admin dashboard.

Spring Security's `hasRole("ADMIN")` checks for the authority `ROLE_ADMIN`. The `roles("ADMIN")` user builder automatically adds the `ROLE_` prefix.

## Authorization Rules

| Role | Student profile | Admin dashboard |
|---|---|---|
| STUDENT | Allowed | Denied (403) |
| ADMIN | Allowed | Allowed |

The rules are implemented in `SecurityConfig.java`:

```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/api/auth/**", "/api/public").permitAll()
    .requestMatchers("/api/admin/**").hasRole("ADMIN")
    .requestMatchers("/api/student/**").hasAnyRole("STUDENT", "ADMIN")
    .anyRequest().authenticated()
)
```

The server must derive roles from trusted user records, not from role values supplied by the client. A user must not be able to grant themselves the ADMIN role by changing a request body or token.
