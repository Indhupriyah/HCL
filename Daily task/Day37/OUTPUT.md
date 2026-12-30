# Day 37 - Logging and Monitoring Output

## Example log format

```text
2026-12-29 09:00:00.100 INFO  [main] [requestId=none] com.hcl.daily.day37.Day37 - Application startup completed
2026-12-29 09:00:01.120 INFO  [main] [requestId=sample-123] com.hcl.daily.day37.Day37 - Demo request received: requestId=sample-123
2026-12-29 09:00:01.125 WARN  [main] [requestId=sample-123] com.hcl.daily.day37.Day37 - Demonstration warning: retry may be required
2026-12-29 09:00:02.200 INFO  [http-nio-8080-exec-1] [requestId=none] MonitoringController - Status endpoint called
```

The lines above are illustrative examples of the configured format, not captured runtime output.

## Endpoints to verify

| Endpoint | Expected purpose |
|---|---|
| GET /api/status | Returns application running message |
| GET /actuator/health | Shows application health status |
| GET /actuator/metrics | Lists available metrics |

## Monitoring checklist

- [ ] Availability: health checks and uptime.
- [ ] Latency: p50, p95, and p99 response times.
- [ ] Errors: HTTP 5xx rate and exception trends.
- [ ] Resources: CPU, memory, JVM heap, disk, and threads.
- [ ] Security: no passwords, tokens, API keys, or unnecessary PII in logs.
- [ ] Operations: log rotation, retention, alert thresholds, and escalation owner.

## Result
SLF4J provides the logging API, Logback writes logs through configured appenders, and Spring Boot Actuator exposes health and metrics endpoints. Correlation IDs help trace related log events.
