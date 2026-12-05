# Stack Trace Analysis

## Self-Created Stack Trace

The following is an illustrative stack trace from a program that tries to call a method on a null student name:

```text
Exception in thread "main" java.lang.NullPointerException:
Cannot invoke "String.trim()" because "name" is null
    at com.hcl.assignment4.NamePrinter.printName(NamePrinter.java:8)
    at com.hcl.assignment4.NamePrinter.main(NamePrinter.java:14)
```

## 1. Exception Type

`NullPointerException`

## 2. Likely Source

The variable `name` is null when `trim()` is called. The code assumes that a valid String was provided but does not check for null first.

## 3. Next Debugging Step

Set a breakpoint immediately before the `trim()` call and inspect the value of `name`. Trace where the value is assigned and add appropriate input validation or a null check before calling methods on it.

## 4. Relation to This Project

The project's `normalizeName()` method uses Apache Commons Lang's `StringUtils.trimToNull()`. The `getResult()` method then checks the returned value and throws a clear `IllegalArgumentException` if the name is blank.

This example is self-created for stack-trace reading practice; it is not an exception produced by the current GradeAnalyzer source.
