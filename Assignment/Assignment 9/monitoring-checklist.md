# Production Monitoring Checklist

## Availability
- [ ] Monitor application health through /actuator/health.
- [ ] Configure an external uptime check.
- [ ] Alert when health checks fail repeatedly or the service is unavailable.
- [ ] Verify restart and recovery procedures.

## Latency
- [ ] Track request duration and p50, p95, and p99 response times.
- [ ] Identify slow endpoints and compare latency with service objectives.
- [ ] Alert on sustained response-time increases.
- [ ] Check database and downstream-service latency.

## Errors
- [ ] Track HTTP 4xx and 5xx rates separately.
- [ ] Monitor exception counts and recurring failures.
- [ ] Alert on sudden increases in server errors.
- [ ] Use correlation IDs to trace requests through logs.
- [ ] Review failures without recording sensitive request data.

## Resource usage
- [ ] Monitor CPU and memory utilization.
- [ ] Monitor JVM heap, garbage collection, and thread usage.
- [ ] Monitor disk space and log-file growth.
- [ ] Monitor connection pools and other constrained resources.
- [ ] Alert before resource exhaustion affects availability.

## Logging and security
- [ ] Use INFO for normal events, WARN for recoverable problems, and ERROR for failed operations.
- [ ] Keep DEBUG and TRACE disabled in normal production operation unless temporarily needed.
- [ ] Never log passwords, tokens, authorization headers, session IDs, or unnecessary PII.
- [ ] Restrict access to logs and management endpoints.
- [ ] Define log retention and rotation policies.
- [ ] Confirm correlation IDs are consistent across related log entries.

## Operational readiness
- [ ] Define alert thresholds, owners, and escalation steps.
- [ ] Test alerts and dashboards before release.
- [ ] Document incident response and rollback procedures.
- [ ] Review monitoring results regularly and tune noisy alerts.
