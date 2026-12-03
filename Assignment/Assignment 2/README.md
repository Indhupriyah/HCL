# Assignment 2 - Modern Java (8–21)

## Questions

1. Build a Stream pipeline to calculate the number of passed students, highest mark and average mark.
2. Use Optional to safely handle a student search that may return no result.
3. Create a text-block based report and use a switch expression to map marks to grades.

## Files

- `Student.java` - Student class with ID, name and marks.
- `Main.java` - Stream operations, Optional search, text block report and switch expression.
- `sample-output.txt` - Sample output produced by the program.

## Functional interfaces used

- **Predicate<Student>** - checks whether a student has scored 50 or above. It is used with the Stream `filter()` operation.
- **ToIntFunction<Student>** - extracts the marks from a Student object. It is used with `mapToInt()`.
- **Consumer<Student>** - accepts each student and prints the student's name, marks and grade. It is used with `forEach()`.

These are functional interfaces because each has one abstract method. Lambda expressions or a method reference provide the implementation.

## Stream operations used

- **stream()** - creates a stream from the student collection.
- **filter()** - keeps only students who scored 50 or above when calculating the pass count and printing passed students.
- **count()** - counts the students who passed.
- **mapToInt()** - converts each Student object into its integer mark.
- **max()** - finds the highest mark. `orElse(0)` provides a fallback if the stream is empty.
- **average()** - calculates the average mark. `orElse(0.0)` provides a fallback if there are no marks.
- **findFirst()** - returns the first matching student as an Optional.

## Optional

The search result is stored in `Optional<Student>`. The `ifPresentOrElse()` method prints the student's name if a match is found; otherwise, it prints a message saying that no student was found. This avoids directly accessing a possibly missing result.

In this example, ID 111 is searched, so the no-result case is demonstrated.

## Text block and switch expression

- A **text block** (triple double quotes) is used to create a readable multi-line report. `formatted()` inserts the calculated values.
- A **switch expression** returns a grade based on the student's marks: A for 90–100, B for 70–89, C for 60–69, D for 50–59 and F below 50.

## Calculation

- Total students: 10
- Passed students (50 or above): 6
- Highest mark: 90
- Average mark: 57.60

The highest mark and average are calculated using all ten students. The pass count includes only students who scored 50 or above.

## How to run

Use JDK 21 or later. Open Terminal inside the `Assignment 2` folder and run:

```bash
javac Student.java Main.java
java Main
```

See `sample-output.txt` for the expected result.
