# Day 35 - SonarQube and AI Test Review Output

## SonarQube Scan
Example command for a configured Maven project:

```bash
mvn clean verify sonar:sonar
```

Expected workflow:
1. Maven compiles the application and runs tests.
2. The scanner submits source and analysis data to the configured SonarQube server.
3. The project dashboard displays detected issues and quality metrics.
4. The developer reviews and fixes relevant findings, then scans again.

The exact findings depend on the source code, scanner configuration, quality profile, and SonarQube server.

## AI-Generated Test Review
For the `EmailService` example, a useful test set should cover:

| Scenario | Expected behavior |
|---|---|
| Valid email and gateway success | Returns true |
| Valid email and gateway failure | Returns false |
| Null, blank, or malformed email | Throws IllegalArgumentException |
| Invalid email | Gateway is not called |
| Valid email | Gateway receives the expected recipient and message |

**Note:** This file records the expected workflow and test cases. No SonarQube scan or test execution is claimed here.
