# Assignment 9 — Logging and Monitoring

## Objective
Add SLF4J logging to a Spring Boot application, choose suitable log levels, include a request/correlation ID in diagnostic logs, remove sensitive information from logs, and prepare a production monitoring checklist.

## Technologies
- Java 21
- Spring Boot 3.4.5
- SLF4J API with Logback (Spring Boot's default logging implementation)
- Spring Boot Actuator
- Maven

## Project structure
~~~text
Assignment 9/
├── pom.xml
├── README.md
├── monitoring-checklist.md
├── sample-sanitized-log.txt
└── src/main/
    ├── java/com/example/loggingmonitoring/
    │   ├── LoggingMonitoringApplication.java
    │   ├── CorrelationIdFilter.java
    │   ├── DemoRequest.java
    │   ├── LoggingController.java
    │   ├── LoggingService.java
    │   └── GlobalExceptionHandler.java
    └── resources/
        ├── application.properties
        └── logback-spring.xml
~~~

## Log-level decisions

| Situation | Level | Reason |
|---|---|---|
| Application startup | INFO | Confirms that the application started successfully. |
| Invalid request / validation failure | WARN | The request cannot be processed, but the application is still running. |
| Unexpected service failure | ERROR | An operation failed and may need investigation. |
| Detailed troubleshooting | DEBUG | Useful during development; normally disabled in production. |
| Very detailed internal diagnostics | TRACE | Noisy low-level details; enable only temporarily when required. |

Never log passwords, access tokens, authorization headers, session IDs, or unnecessary personal information. Log a safe event description and correlation ID instead.

## Run the application
Install Java 21 and Maven. From this directory, run:

~~~bash
mvn spring-boot:run
~~~

The application starts at http://localhost:8080.

## Test the endpoints

1. Successful request:

~~~bash
curl -i http://localhost:8080/api/logging/hello
~~~

2. Valid request:

~~~bash
curl -i -X POST http://localhost:8080/api/logging/validate \
  -H "Content-Type: application/json" \
  -d '{"message":"Hello from the client"}'
~~~

3. Validation failure (message is blank):

~~~bash
curl -i -X POST http://localhost:8080/api/logging/validate \
  -H "Content-Type: application/json" \
  -d '{"message":" "}'
~~~

4. Simulated service failure:

~~~bash
curl -i http://localhost:8080/api/logging/failure
~~~

Each response includes an X-Correlation-ID header. The same ID is added to log entries generated while handling that request. If the caller does not send a valid ID, the filter generates a UUID.

## Monitoring endpoints
Spring Boot Actuator exposes:
- GET /actuator/health — application health.
- GET /actuator/info — application information.
- GET /actuator/metrics — available metrics.

Only these endpoints are exposed over HTTP in this example. In production, protect management endpoints with authentication and network restrictions. Do not expose sensitive environment or configuration data.

## Submission evidence
See sample-sanitized-log.txt for an illustrative log extract and monitoring-checklist.md for the production checklist.

The sample log is illustrative, not captured from a live run. Run the commands above to generate actual logs locally.
