# Day 32 - Expected Test Results

The examples are illustrative JUnit 5 and Mockito tests. Run them from a Java test project with the required JUnit Jupiter, JUnit Params, Mockito Core, and Mockito JUnit Jupiter dependencies.

## Expected Results

| Test | Expected result |
|---|---|
| addsTwoNumbers | Passed - 10 + 5 = 15 |
| divisionByZeroThrowsException | Passed - expected exception is thrown |
| addsDifferentInputs (2, 3) | Passed - 5 |
| addsDifferentInputs (10, 5) | Passed - 15 |
| addsDifferentInputs (-2, 2) | Passed - 0 |
| returnsNameFromRepository | Passed - mocked repository returns Aarav |
| capturesSavedStudentName | Passed - captured argument is Deepa |

**Note:** The Mockito test is shown as a commented example because it requires the Mockito imports and test class to be placed in a separate test source file. These are expected outcomes, not a claim that the tests were executed here.
