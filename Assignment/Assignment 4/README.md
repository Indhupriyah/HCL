# Assignment 4 — Maven, IDE, and Debugging

## 1. Create a Maven Java Project

This assignment uses the standard Maven directory structure:

```text
Assignment 4/
├── pom.xml
├── README.md
├── debugging-report.md
├── stack-trace-analysis.md
├── test-output.txt
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── hcl/
    │               └── assignment4/
    │                   └── GradeAnalyzer.java
    └── test/
        └── java/
            └── com/
                └── hcl/
                    └── assignment4/
                        └── GradeAnalyzerTest.java
```

## 2. External Dependency

The project uses **Apache Commons Lang 3**. Its `StringUtils` class provides useful string-handling methods. This project uses `StringUtils.trimToNull()` to normalize a student's name and handle blank input consistently instead of writing that utility logic manually.

JUnit 5 is also included as a test dependency so the program can be tested automatically.

## 3. Maven Commands

Run these commands from the Assignment 4 project directory:

```bash
mvn clean
mvn compile
mvn test
mvn package
```

- `clean` removes the previous build output.
- `compile` compiles the main source code.
- `test` compiles and runs the automated tests.
- `package` runs the earlier lifecycle phases and creates a JAR file in `target/`.

## 4. Debugging

The original logical defect and its correction are documented in [debugging-report.md](debugging-report.md).

To practise in an IDE:
1. Open `GradeAnalyzer.java`.
2. Set a breakpoint on the `isPass(int marks)` return statement.
3. Run `GradeAnalyzerTest` in Debug mode.
4. Inspect the `marks` variable when its value is exactly 50.
5. Step over the return statement and compare the result with the test expectation.

## 5. Stack Trace

A self-created example stack trace, its exception type, likely source and next debugging step are documented in [stack-trace-analysis.md](stack-trace-analysis.md).

## Submission Contents

- `pom.xml`
- Java source code
- JUnit test source code
- `test-output.txt`
- `debugging-report.md`
- `stack-trace-analysis.md`

The test-output file contains an illustrative successful Maven test summary. Run the Maven commands locally to generate and verify your own build output.
