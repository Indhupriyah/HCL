# Day 31 - AI Integration: Security Configuration Review

**Date:** 21.12.2026

## Topics Covered
- Reviewing Copilot-generated security configurations
- Identifying security weaknesses in AI-generated authentication code
- Checking authorization rules and password handling
- Reviewing JWT validation and token storage
- Applying secure coding practices

## 1. Reviewing AI-Generated Security Configurations
AI coding assistants can generate Spring Security configurations quickly. However, generated code may contain incorrect access rules, outdated APIs or insecure defaults. Generated code must be reviewed and tested before use.

## 2. Common Security Issues

### Issue 1: Permitting Every Request
Problem: Configuring every request with permitAll makes all endpoints publicly accessible.
Improvement: Permit only public endpoints and require authentication for protected resources.

### Issue 2: Plain-Text Passwords
Problem: If the database is exposed, plain-text passwords can be read directly.
Improvement: Store passwords using a password hashing algorithm such as BCrypt through Spring Security's PasswordEncoder.

### Issue 3: Hardcoded Secrets
Problem: A secret committed to a public repository can be copied and misused.
Improvement: Load secrets from environment variables or a secure secrets manager.

### Issue 4: Incorrect Role Checks
Problem: A user with a normal student role might accidentally receive administrative access.
Improvement: Define role-based rules clearly and test both allowed and denied requests. Spring's hasRole("ADMIN") normally checks for the authority ROLE_ADMIN.

### Issue 5: Weak JWT Validation
Problem: Accepting a token without verifying its signature or expiration can allow unauthorized access.
Improvement: Verify the signature and expiration, and validate issuer and audience when the application uses them.

### Issue 6: Long-Lived Access Tokens
Problem: A stolen token remains usable for a longer period.
Improvement: Use short-lived access tokens and a carefully designed refresh-token mechanism.

### Issue 7: Sensitive Information in Logs
Problem: Logging passwords, access tokens or refresh tokens can expose user credentials.
Improvement: Never log authentication secrets or complete bearer tokens.

### Issue 8: Disabling CSRF Without Understanding the Application
Problem: Disabling CSRF in a browser-based session application can expose users to cross-site request forgery.
Improvement: Choose CSRF settings based on the authentication mechanism and how the browser sends credentials. Stateless bearer-token APIs and cookie-based applications have different risks.

## 3. Practical Exercise
1. Ask GitHub Copilot to generate a Spring Security configuration for a student management REST API.
2. Review every endpoint access rule.
3. Check whether passwords are encoded before storage.
4. Verify that ADMIN-only endpoints cannot be accessed by STUDENT users.
5. Check JWT signature and expiration validation.
6. Search for hardcoded secrets and sensitive information in logs.
7. Test unauthorized and forbidden requests.
8. Correct the identified issues and test the configuration again.

## 4. Example AI Prompt
Review this Spring Security configuration for a Spring Boot REST API. Identify insecure authorization rules, plain-text password handling, hardcoded secrets, incorrect role checks and missing JWT validation. Suggest corrections and explain why each change is necessary. Do not assume the generated code is secure without testing it.

## 5. Key Learning
- AI-generated code is a starting point, not a security guarantee.
- Authentication and authorization must both be checked.
- Passwords must be securely hashed.
- Secrets must not be committed to source control.
- JWT signatures and expiry must be validated.
- Security tests should include both successful and denied requests.

## Conclusion
I learned how to review AI-generated Spring Security configurations, identify common authentication and authorization weaknesses, and apply security checks before accepting generated code.
