# Question 1 - Login-to-Protected-Request Flow

## Flow Diagram

```mermaid
flowchart TD
    A[Client enters username and password] --> B[POST /api/auth/login]
    B --> C[AuthenticationManager verifies credentials]
    C -->|Invalid credentials| D[401 Unauthorized]
    C -->|Valid credentials| E[JwtService creates signed access token]
    E --> F[Server returns access token]
    F --> G[Client sends protected request]
    G --> H[Authorization: Bearer token]
    H --> I[JwtAuthenticationFilter extracts token]
    I --> J[Verify signature and expiration]
    J -->|Invalid or expired| K[401 Unauthorized]
    J -->|Valid| L[Load user and authorities]
    L --> M[Set SecurityContext]
    M --> N[Authorization rules check role]
    N -->|Insufficient role| O[403 Forbidden]
    N -->|Allowed| P[Controller returns response]
```

## Explanation

1. **Login:** The client sends its username and password to the login endpoint over HTTPS.
2. **Credential verification:** Spring Security's AuthenticationManager checks the credentials against the configured UserDetailsService.
3. **Token generation:** If credentials are valid, JwtService creates a signed access token containing the username as the subject and an expiration time.
4. **Token delivery:** The server returns the token to the client. The client must store it securely.
5. **Protected request:** The client sends the token in the Authorization header using the Bearer scheme.
6. **Token validation:** JwtAuthenticationFilter extracts the token. JwtService verifies its signature and expiration.
7. **Authentication context:** The application loads the user's authorities and stores an authenticated object in the SecurityContext.
8. **Authorization:** Spring Security checks the endpoint's role requirements.
9. **Response:** The request succeeds if the user has the required authority. Invalid authentication results in 401; insufficient permission results in 403.

A JWT payload is encoded, not encrypted by default. Do not place passwords or confidential data in it.
