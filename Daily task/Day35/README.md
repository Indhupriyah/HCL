# Day 35 - SonarQube and AI-Assisted Testing

**Date:** 26.12.2026

## Topics Covered
- SonarQube overview
- Scanning a project
- Reading analysis results
- Fixing common issue types: bugs, code smells, and vulnerabilities
- Generating test cases with GitHub Copilot
- Critically reviewing AI-generated mocks for correctness

## 1. SonarQube
SonarQube is a code quality and security analysis platform. It scans source code and reports issues that may affect reliability, maintainability, and security.

Common issue categories:
- Bugs: code patterns that may cause incorrect behavior.
- Code smells: maintainability problems that make code harder to understand or change.
- Vulnerabilities: security weaknesses that may expose an application to attack.
- Security Hotspots: code requiring manual security review.

## 2. Scanning a Project
A typical analysis workflow is:
1. Configure the project and analysis tool.
2. Connect the scanner to the SonarQube server.
3. Run the scanner using the project's build configuration.
4. Open the project dashboard.
5. Review issue descriptions and affected code.
6. Fix important issues and run the analysis again.

For a Maven project with SonarScanner for Maven configured, a common command is:

```bash
mvn clean verify sonar:sonar
```

The server URL, project key, and authentication token must be configured for the environment. Never commit a real analysis token to Git.

## 3. Reading Results
Review the issue explanation, severity, affected line, and suggested remediation. Do not blindly apply a suggested fix: check whether it preserves the application's behavior and security requirements.

## 4. AI Integration with GitHub Copilot
Copilot can suggest test cases and Mockito setup based on existing code. Generated tests may still contain incorrect assumptions, weak assertions, unnecessary mocks, or incorrect stubbing.

### Review Checklist
- Does the test describe a real requirement?
- Is the expected result correct?
- Is the mock replacing the correct dependency?
- Does the stub match the arguments used by the production code?
- Does verification check a meaningful interaction?
- Are edge cases and failure paths covered?
- Could the test pass even if the production behavior is wrong?

## 5. Practical Exercise
1. Scan a Java project with SonarQube.
2. Review one bug, one code smell, and one security-related finding.
3. Fix issues without changing intended behavior.
4. Ask Copilot to generate unit tests for a service method.
5. Inspect each mock and stub.
6. Strengthen assertions and add negative test cases.
7. Run tests again and compare the analysis results.

## 6. Key Learning
- Static analysis helps identify potential defects and maintainability issues.
- Findings need developer review; not every warning has the same priority.
- AI-generated tests are suggestions, not verified specifications.
- Correct mocks and meaningful assertions are essential for trustworthy tests.

## Conclusion
I learned the purpose of SonarQube, how to scan and review code-quality findings, and how to critically evaluate test cases and mocks generated with GitHub Copilot.
