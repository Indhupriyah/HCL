# Day 37 - Logging and Monitoring

**Date:** 29.12.2026

## Topics Covered
- Structured logging with SLF4J and Logback
- Log levels: TRACE, DEBUG, INFO, WARN, and ERROR
- Log appenders and log output destinations
- Safe logging: what to record and what not to record
- Spring Boot Actuator health endpoints and metrics
- Production monitoring awareness

## 1. SLF4J and Logback
SLF4J is a logging facade. It provides a common logging API that application code can use without depending directly on a specific logging implementation. Logback is the logging implementation used by default in a typical Spring Boot application.

Example:
```java
private static final Logger logger = LoggerFactory.getLogger(OrderService.class);
logger.info("Order processed: orderId={}", orderId);
logger.warn("Payment retry required: orderId={}", orderId);
logger.error("Order processing failed: orderId={}", orderId, exception);
```

Use parameterized messages (`{}`) instead of building log strings unnecessarily.

## 2. Log Levels

| Level | Purpose | Example |
|---|---|---|
| TRACE | Very detailed internal flow | Detailed method-level diagnostic |
| DEBUG | Development troubleshooting | Selected configuration or processing details |
| INFO | Normal application events | Application started, order processed |
| WARN | Unexpected but recoverable condition | Retry required, invalid user input |
| ERROR | Operation failed | Database unavailable, payment operation failed |

Production applications usually use INFO as the baseline. DEBUG and TRACE should be enabled only when needed because they can create large volumes of logs.

## 3. Log Appenders
An appender determines where logs are written:
- ConsoleAppender: writes logs to the terminal or container console.
- FileAppender: writes logs to a file.
- RollingFileAppender: writes to files and rotates them based on size or date.

The `logback-spring.xml` file in this folder configures console and rolling-file appenders. File rotation helps prevent a single log file from growing without limit.

## 4. What to Log and What NOT to Log

**Log:**
- Event name and outcome
- Timestamp and severity
- Request or correlation ID
- Safe business identifiers such as an internal order ID
- Exception details needed for debugging, after checking they contain no secrets

**Never log:**
- Passwords or one-time passwords
- Access tokens, refresh tokens, API keys, or authorization headers
- Session cookies or full payment-card details
- Unnecessary personal information (PII)
- Full request bodies when they may contain sensitive data

Do not assume that masking a password in the UI makes it safe to log. Sensitive values must be excluded or reliably redacted before logging.

## 5. Correlation ID
A correlation ID connects log events belonging to the same request. The example uses SLF4J MDC (Mapped Diagnostic Context) to add a request ID to each log line. In a real web application, a servlet filter or tracing library should create/read the ID and clear MDC after the request to avoid leaking it between threads.

## 6. Spring Boot Actuator
Actuator provides operational endpoints:
- `/actuator/health`: reports application health.
- `/actuator/metrics`: lists available application and JVM metrics.
- `/actuator/metrics/{metric.name}`: shows measurements for a selected metric, for example `jvm.memory.used`.

The included `application.properties` exposes only health and metrics over HTTP. In production, protect management endpoints with authentication and network restrictions. Do not expose environment, configuration, or sensitive details publicly.

## 7. Production Monitoring Checklist
- Availability: health checks, uptime, restart status.
- Latency: response-time percentiles (p50, p95, p99), slow endpoints.
- Errors: HTTP 5xx rate, exception count, repeated failures.
- Resources: CPU, memory, JVM heap, garbage collection, disk, and thread usage.
- Operations: alert thresholds, dashboard ownership, log retention, and incident escalation.

## Run
Install Java 21 and Maven. From this folder run:

```bash
mvn spring-boot:run
```

Then open `http://localhost:8080/actuator/health` and `http://localhost:8080/actuator/metrics`.

## Key Learning
Logging helps explain what an application is doing; monitoring helps determine whether it is healthy and meeting operational expectations. Logs must be useful without exposing secrets or personal data.
