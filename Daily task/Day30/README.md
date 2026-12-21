# Day 30 - JWT Authentication

**Date:** 19.12.2026

## Topics Covered
- JWT token structure
- Login flow
- Token validation
- Stateless authentication
- Refresh tokens

## 1. What is JWT?
JWT stands for JSON Web Token. It is a compact token format used to transfer claims between an application and a client.

After successful login, the server can issue a signed access token. The client sends that token with later requests so the server can authenticate each request.

## 2. JWT Structure
A JWT has three parts separated by dots:

    Header.Payload.Signature

- Header: Contains information such as token type and signing algorithm.
- Payload: Contains claims such as subject and expiration time.
- Signature: Allows the server to verify that the token has not been changed.

The payload is Base64URL-encoded, not encrypted by default. Do not store passwords or sensitive secrets in it.

## 3. Login Flow
1. The user submits login credentials.
2. The server verifies the credentials.
3. The server creates and signs an access token.
4. The client stores the token securely.
5. The client sends the token in the Authorization header as Bearer token.
6. A security filter validates the token.
7. If valid, the request continues with an authenticated security context.

## 4. Token Validation
The server should verify the token signature, expiration time, expected issuer and audience when configured, and required claims. A malformed, expired or incorrectly signed token must be rejected.

## 5. Stateless Authentication
In stateless authentication, the server does not maintain a traditional HTTP session for each authenticated client. Each request carries its authentication token. Token expiry, revocation and secure storage still need careful handling.

## 6. Refresh Tokens
An access token should have a relatively short lifetime. A refresh token can be used to obtain a new access token without asking the user to log in again.

Refresh tokens should be stored securely, revocable, rotated where appropriate, protected against reuse and theft, and have an expiry policy.

## 7. Practical Implementation
The Java files demonstrate token creation, validation and request filtering using the JJWT library. Add compatible JJWT API, implementation and Jackson dependencies to the Spring Boot project. The examples use the JJWT 0.12 API.

Configure a strong Base64-encoded secret using the JWT_SECRET environment variable. Do not commit real secrets to GitHub.

Register the JWT filter before UsernamePasswordAuthenticationFilter in the Spring Security filter chain and configure stateless sessions. A login endpoint must authenticate credentials before issuing a token.

The examples do not implement refresh-token storage or rotation; those require a separate secure design.

## Important Notes
- Use HTTPS.
- Never commit the JWT signing secret.
- Do not log passwords or complete bearer tokens.
- Validate the signature and expiration on every request.
- The JWT payload is readable by anyone holding the token unless separately encrypted.

## Conclusion
I learned the JWT structure, how login credentials are exchanged for a signed access token, how a filter validates bearer tokens, and why stateless authentication and refresh-token security are important.
