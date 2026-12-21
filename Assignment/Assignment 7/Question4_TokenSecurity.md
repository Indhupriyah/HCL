# Question 4 - Token Expiry, Signature Validation and Refresh-Token Risks

## 1. Token Expiry

An access token contains an expiration claim, usually represented by `exp`. Once the expiry time has passed, the server must reject the token.

Short-lived access tokens reduce the period in which a stolen token can be used. The sample project uses a 15-minute access-token lifetime. The client must log in again or use a properly designed refresh-token flow after expiry.

## 2. Signature Validation

The JWT signature protects the integrity of the token. When a request arrives, the server verifies the signature using the expected key and algorithm.

If an attacker changes the payload, signature verification should fail. The server should also validate expiration and, where applicable, issuer and audience claims.

The JWT payload is not encrypted by default. Anyone who obtains the token can usually decode and read its claims. Never include passwords or sensitive personal data in the payload.

## 3. Refresh-Token Risks

A refresh token can be exchanged for a new access token after the access token expires. Because refresh tokens may remain valid longer, theft can give an attacker continued access.

Main risks:
- **Theft:** Malware or insecure storage can expose the refresh token.
- **Replay:** A stolen token may be reused by an attacker.
- **Long lifetime:** A token that never expires creates prolonged risk.
- **No revocation:** A compromised token may remain usable after logout.
- **Improper storage:** Exposing tokens in logs, URLs or browser-accessible storage can lead to theft.

## 4. Mitigations

- Use short-lived access tokens.
- Store refresh tokens securely and never log them.
- Rotate refresh tokens after use and detect reuse.
- Revoke refresh tokens on logout, password change or suspected compromise.
- Store only a hash of refresh tokens server-side where practical.
- Use HTTPS and validate token signature, expiry, issuer and audience.
- Apply secure cookie attributes if refresh tokens are stored in cookies.

The sample assignment implements access-token generation and validation only. It does not claim to implement refresh-token rotation or revocation.
