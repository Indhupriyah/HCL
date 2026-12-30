# Production Monitoring Checklist

## 1. Availability
- [ ] Monitor the application health endpoint: /actuator/health.
- [ ] Configure an external uptime check from outside the application host.
- [ ] Alert when health checks fail repeatedly or the service becomes unavailable.
- [ ] Verify restart and recovery procedures.

## 2. Latency
- [ ] Track request duration and response time percentiles (p50, p95, p99).
- [ ] Monitor slow endpoints and compare latency with the agreed service objective.
- [ ] Alert on sustained increases in response time.
- [ ] Check database and downstream-service latency where applicable.

## 3. Errors
- [ ] Track HTTP 4xx and 5xx response rates separately.
- [ ] Monitor exception counts and recurring error messages.
- [ ] Alert on sudden increases in server errors.
- [ ] Use correlation IDs to trace a request across application logs.
- [ ] Review logs for repeated failures without recording sensitive request data.

## 4. Resource usage
- [ ] Monitor CPU and memory utilization.
- [ ] Monitor JVM heap, garbage collection, and thread usage.
- [ ] Monitor disk space and log-file growth.
- [ ] Monitor connection pools and other constrained resources.
- [ ] Configure alerts before resource exhaustion affects availability.

## 5. Logging and security
- [ ] Use INFO for normal lifecycle events, WARN for recoverable or suspicious conditions, and ERROR for failed operations.
- [ ] Keep DEBUG/TRACE disabled in normal production operation unless temporarily needed.
- [ ] Never log passwords, tokens, authorization headers, session identifiers, or unnecessary personal information.
- [ ] Restrict access to logs and management endpoints.
- [ ] Define log retention, rotation, and access-review procedures.
- [ ] Confirm correlation IDs are present and consistent across related log entries.

## 6. Operational readiness
- [ ] Define alert thresholds, owners, and escalation steps.
- [ ] Test alerts and dashboards before release.
- [ ] Document incident response and rollback procedures.
- [ ] Review monitoring results regularly and tune noisy alerts.
