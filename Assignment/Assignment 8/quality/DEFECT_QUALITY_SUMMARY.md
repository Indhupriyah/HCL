# Defect and Code-Quality Summary

## Scope
This summary records a manual review of the Assignment 8 sample code. It is not a SonarQube-generated report.

## Findings and Classification

| Finding / risk | Classification | Severity | Action |
|---|---|---|---|
| Marks outside 0-100 could produce an invalid grade | Potential bug | High | GradeCalculator validates the range and has negative tests |
| Blank student names could enter the service through direct calls | Input-validation risk | Medium | REST DTO uses @NotBlank; service-level validation can be added if service is called outside the controller |
| Missing student ID could otherwise cause an unclear response | Error-handling risk | Medium | StudentNotFoundException is translated to HTTP 404 |
| Concurrent requests could generate duplicate IDs with a simple counter | Reliability risk | High | AtomicLong generates IDs safely for this in-memory example |
| In-memory storage loses data on restart | Design limitation | Low | Replace with a persistent database for a production application |
| Coverage alone may miss incorrect assertions or untested requirements | Test-quality risk | Medium | Tests assert boundary grades, repository calls, REST status and response fields |

## Scan Status
A SonarQube scan has not been run. A SonarQube server URL and authentication token were not available in the execution environment. The `sonar-project.properties` file and Maven configuration are provided so the scan can be run when a server is available.

## Severity Meaning
- **High:** Can cause incorrect results or significant reliability problems.
- **Medium:** Can cause invalid input, poor error behavior, or weak test confidence.
- **Low:** A known limitation that is acceptable for this learning example but should be addressed before production use.

## Conclusion
The project includes tests for grade boundaries, invalid marks, service-repository interactions, and REST behavior. JaCoCo measures executed code but does not establish correctness. Review the generated reports and any SonarQube findings after running the build.
