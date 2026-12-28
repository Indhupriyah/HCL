# Day 34 - JaCoCo Report and Expected Results

## Commands
```bash
mvn clean test
mvn jacoco:report
```

Open the generated report:

```
target/site/jacoco/index.html
```

## Coverage Practice
For `DiscountCalculator`, write tests for:
- Negative amount (exception path)
- Premium member (20% discount)
- Non-premium member with amount at least 1000 (10% discount)
- Non-premium member below 1000 (0% discount)

A complete set of tests should exercise each decision outcome in the example. The exact coverage percentage depends on the tests and report configuration.

## Important
Coverage is a measurement, not proof that code is correct. Review assertions, boundary values, exception paths, and the usefulness of each test.
