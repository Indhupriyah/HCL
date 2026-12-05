# Debugging Report

## Program

GradeAnalyzer — checks whether a student has passed based on a pass mark of 50.

## 1. Logical Defect

The first version of the `isPass()` method used:

```java
return marks > PASS_MARK;
```

This condition incorrectly classified a student who scored exactly 50 as failed. The required rule is that 50 or more is a pass.

## 2. How the Defect Was Identified

A JUnit test was added for the boundary value:

```java
assertTrue(analyzer.isPass(50));
```

The test failed with the original condition because `50 > 50` is false.

## 3. Breakpoint and Variable Inspection

In the IDE:
1. Set a breakpoint inside `isPass(int marks)`.
2. Run the boundary-value test in Debug mode.
3. Inspect `marks` (50) and `PASS_MARK` (50).
4. Step over the return statement and observe the boolean result.
5. Compare the result with the expected pass condition.

## 4. Correction

Changed the comparison from greater-than to greater-than-or-equal-to:

```java
return marks >= PASS_MARK;
```

## 5. Verification

The test cases cover marks above, equal to and below the pass mark. The corrected method returns true for 50 and 75, and false for 49.

## Conclusion

The defect was caused by an incorrect boundary comparison. A breakpoint and variable inspection helped identify the values involved, and a boundary-value unit test verifies the correction.
