# Assessment 1 – Student Performance Analytics and Management System

## Objective
A Java console application that stores student academic records and uses functional programming, lambda expressions, Streams API, Optional, Comparator, Collectors, immutable collection access, and CompletableFuture to analyse performance.

## Project files
- `Student.java` – Student model with ID, name, department, semester, three subject marks, total, and percentage.
- `StudentPerformanceAnalytics.java` – Adds 10 sample students and performs the required analytics.
- `Output.txt` – Sample console output.

## Requirements covered
1. Adds 10 student records and displays all records.
2. Filters students scoring above 75% using a Stream predicate.
3. Calculates average student percentage using `mapToDouble()` and `average()`.
4. Finds the highest-scoring student using `max()` and `Optional`.
5. Groups students by department using `Collectors.groupingBy()`.
6. Sorts students by total marks using `Comparator`.
7. Handles a missing student search using `Optional`.
8. Generates department-wise student count, average percentage, and topper.
9. Uses lambda expressions and method references.
10. Uses an unmodifiable collection view and `CompletableFuture` for asynchronous report generation.

## How to run
Open Terminal in this folder and run:

```bash
javac Student.java StudentPerformanceAnalytics.java
java StudentPerformanceAnalytics
```

Requires Java 8 or later. The application uses Java 8-compatible APIs.

## Note
The sample student names and marks are demonstration data. Replace them with actual records when adapting the application for a college.
