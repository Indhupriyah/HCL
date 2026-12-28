# Assignment 8 - Backend Testing and Code Quality

## Objective
Build and test a small Spring Boot student service and a grade calculator. The assignment demonstrates JUnit 5 unit tests, parameterized boundary tests, Mockito-based service tests, MockMvc integration tests, JaCoCo coverage reporting, and code-quality review.

## Requirements
- Java 21
- Maven 3.8+
- Spring Boot 3.4.5
- Internet access on the first Maven build to download dependencies

## Project Structure

```text
Assignment 8/
├── pom.xml
├── README.md
├── sonar-project.properties
├── src/
│   ├── main/java/com/hcl/assignment8/
│   │   ├── Assignment8Application.java
│   │   ├── controller/StudentController.java
│   │   ├── dto/StudentRequest.java
│   │   ├── model/Student.java
│   │   ├── repository/StudentRepository.java
│   │   ├── repository/InMemoryStudentRepository.java
│   │   └── service/StudentService.java
│   └── test/java/com/hcl/assignment8/
│       ├── controller/StudentControllerIntegrationTest.java
│       ├── service/StudentServiceTest.java
│       └── service/GradeCalculatorTest.java
├── quality/DEFECT_QUALITY_SUMMARY.md
└── .github/workflows/assignment-8-tests.yml
```

## 1. Run the Tests

Open a terminal in this Assignment 8 folder:

```bash
mvn clean verify
```

This command compiles the project, runs JUnit tests, creates Surefire test reports, and generates the JaCoCo coverage report.

## 2. View Test and Coverage Reports

After a successful build:

- JUnit/Surefire reports: `target/surefire-reports/`
- JaCoCo HTML report: `target/site/jacoco/index.html`
- JaCoCo XML report: `target/site/jacoco/jacoco.xml`

The GitHub Actions workflow also runs `mvn clean verify` on pushes and pull requests affecting this assignment. It uploads the Surefire and JaCoCo reports as a workflow artifact named `assignment-8-test-and-coverage-reports`.

## 3. Test Coverage

### Grade calculator boundary cases

| Marks | Expected grade |
|---:|:---:|
| 0 | F |
| 49 | F |
| 50 | C |
| 74 | C |
| 75 | B |
| 100 | A |

The calculator rejects marks below 0 or above 100.

### Student service tests
Mockito replaces the repository dependency. Tests verify returned data, repository interactions, saved student values, and not-found behavior.

### REST integration test
MockMvc sends HTTP requests through the Spring MVC application context. The integration test checks student creation and retrieval using the REST endpoints.

## 4. Code Coverage: What It Does and Does Not Prove

Coverage reports show which lines, instructions, methods, and branches were executed while tests ran. They help identify code that may not have been exercised.

Coverage does **not** prove that:
- the requirements are correct or complete;
- assertions check the right outcomes;
- all possible inputs and edge cases are tested;
- the application is free from defects or security vulnerabilities;
- the tests would detect every regression.

A high percentage can still come from weak tests. Review assertions and test meaningful normal, boundary, and failure behavior.

## 5. Code Quality Scan

A SonarQube project configuration is included in `sonar-project.properties`. To run a scan, a reachable SonarQube server and a valid token are required:

```bash
mvn clean verify sonar:sonar \
  -Dsonar.host.url=https://your-sonarqube-server \
  -Dsonar.token=YOUR_TOKEN
```

Do not commit the token. Use an environment variable or CI secret. The quality summary classifies representative findings and explains the scan limitation in this repository.

## 6. Submission Contents

- Main and test source files
- Parameterized boundary tests
- Mockito service tests
- MockMvc integration test
- Maven Surefire and JaCoCo report generation configuration
- GitHub Actions workflow to run tests and upload reports
- Defect and quality summary

**Execution note:** Source files and report-generation automation are committed. A local Maven execution and SonarQube scan were not performed in this environment because Maven and a configured SonarQube server/token were not available. Do not treat generated report paths as existing until `mvn clean verify` or the GitHub Actions workflow completes successfully.
