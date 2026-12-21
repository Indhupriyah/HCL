# Day 29 - Authentication and Authorization

**Date:** 18.12.2026

## Topics Covered
- Authentication and authorization concepts
- Spring Security filter chain
- Security configuration and implementation
- Password encoding and role-based access control

## Authentication and Authorization
Authentication verifies who a user is. Authorization determines what an authenticated user is allowed to access.

For example, a student can access student resources while an administrator can access administrative resources.

## Spring Security Filter Chain
Spring Security processes incoming HTTP requests through a chain of filters before they reach a controller. These filters can read credentials, establish the security context, check authorization rules and reject unauthorized requests.

The SecurityFilterChain bean configures HTTP security in modern Spring Security applications.

## Practical Implementation
The SecurityConfig.java file:
- Permits the /public endpoint.
- Requires authentication for other endpoints.
- Restricts /admin to users with the ADMIN role.
- Uses BCrypt to encode passwords.
- Configures HTTP Basic authentication for this learning example.

HTTP Basic is used here to understand the filter chain. Use HTTPS in deployed applications. A token-based approach may be more suitable for a REST API.

### Testing

| Request | Expected result |
|---|---|
| GET /public without credentials | Allowed |
| GET /student without credentials | 401 Unauthorized |
| GET /student with student credentials | Allowed |
| GET /admin with student credentials | 403 Forbidden |
| GET /admin with admin credentials | Allowed |

The sample credentials are only for local learning. Do not use hardcoded passwords or in-memory users in a real application.

## Important Classes
- @Configuration - Declares a configuration class.
- @Bean - Registers an object in the Spring container.
- SecurityFilterChain - Defines HTTP security rules.
- UserDetailsService - Loads user details.
- PasswordEncoder - Encodes and verifies passwords.
- BCryptPasswordEncoder - Provides BCrypt password hashing.

## Conclusion
I learned the difference between authentication and authorization, how Spring Security filters requests, and how to configure endpoint access based on authentication and roles.
