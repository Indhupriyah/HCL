# Assignment 9 — Logging and Monitoring

## Objective
Add SLF4J logging to a Spring Boot application, choose appropriate log levels, include a request/correlation identifier in diagnostic logs, avoid logging sensitive information, and prepare a production monitoring checklist.

## Technologies
- Java 21
- Spring Boot 3.4.5
- SLF4J with Logback
- Spring Boot Actuator
- Maven

## Log-level decisions

| Situation | Level | Reason |
|---|---|---|
| Application startup | INFO | Confirms successful startup. |
| Validation failure | WARN | The request is invalid, but the application can continue. |
| Service failure | ERROR | An operation failed and needs investigation. |
| Detailed troubleshooting | DEBUG | Useful during development; normally disabled in production. |
| Very detailed diagnostics | TRACE | Noisy low-level details; enable temporarily when required. |

## Correlation ID
The `CorrelationIdFilter` reads a valid `X-Correlation-ID` request header or generates a UUID. It stores the value in SLF4J MDC so logs generated during that request include the same identifier. The filter removes the MDC value in a `finally` block to prevent it leaking to another request.

## Sensitive information
Never log passwords, OTPs, access or refresh tokens, API keys, authorization headers, session cookies, full payment-card details, or unnecessary personal information. Log safe event descriptions and correlation IDs instead.

## Run
Install Java 21 and Maven, then run:

```bash
mvn spring-boot:run
```

The application starts at `http://localhost:8080`.

## Test endpoints

Successful request:
```bash
curl -i http://localhost:8080/api/logging/hello
```

Valid request:
```bash
curl -i -X POST http://localhost:8080/api/logging/validate \
  -H "Content-Type: application/json" \
  -d '{"message":"Hello from client"}'
```

Validation failure:
```bash
curl -i -X POST http://localhost:8080/api/logging/validate \
  -H "Content-Type: application/json" \
  -d '{"message":" "}'
```

Simulated service failure:
```bash
curl -i http://localhost:8080/api/logging/failure
```

Each response includes an `X-Correlation-ID` header.

## Actuator endpoints
- `GET /actuator/health` — application health.
- `GET /actuator/info` — basic application information.
- `GET /actuator/metrics` — available metrics.

Management endpoints should be protected with authentication and network restrictions in production.

## Submission
- `sample-sanitized-log.txt` contains an illustrative sanitized log extract.
- `monitoring-checklist.md` covers availability, latency, errors, and resource usage.

The sample log is illustrative, not captured from a live run.
