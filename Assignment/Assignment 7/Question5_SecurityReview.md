# Question 5 - Review of a Sample Security Configuration

## Sample Insecure Configuration

The following configuration is intentionally weak and must not be used in a real application:

```java
http
    .csrf(csrf -> csrf.disable())
    .authorizeHttpRequests(auth -> auth
        .anyRequest().permitAll()
    )
    .httpBasic(Customizer.withDefaults());
```

## Weaknesses and Missing Controls

1. **All endpoints are public:** `anyRequest().permitAll()` allows unauthenticated users to access every endpoint. Require authentication for protected routes.
2. **No role-based restrictions:** The configuration does not separate ADMIN and STUDENT permissions. Use `hasRole` or `hasAuthority` for sensitive endpoints.
3. **CSRF disabled without context:** Disabling CSRF may be unsafe for browser applications using cookie-based authentication. Decide based on the authentication mechanism and browser behavior.
4. **No JWT validation:** If the application uses JWT, it must verify token signature and expiration before trusting claims.
5. **No token expiry policy:** Long-lived or non-expiring access tokens increase the impact of token theft. Use short-lived access tokens.
6. **No secure password policy shown:** Passwords must be hashed with a suitable password encoder such as BCrypt or Argon2, not stored as plain text.
7. **No secret management:** Signing keys and credentials must not be hardcoded or committed to Git.
8. **No rate limiting or login abuse protection:** Repeated login attempts can enable password guessing. Add throttling and monitoring at an appropriate layer.
9. **No security test evidence:** Access rules should be tested for anonymous, STUDENT and ADMIN users, including denied requests.
10. **No safe error/logging guidance:** Avoid logging passwords and bearer tokens or returning internal exception details to clients.

## Review Conclusion

A secure configuration should explicitly allow public routes, authenticate protected routes, enforce least-privilege role rules, validate tokens, protect secrets and passwords, and include tests for both successful and denied access.
