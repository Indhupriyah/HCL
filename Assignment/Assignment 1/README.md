# Assignment 1 - Student Filtering

## Question

1. Create a Student class with student ID, name and marks. Store at least ten students in a collection.
2. Use Predicate to filter students who scored 50 or above. Use Function to convert each student into a display string and Consumer to print the result.

## Files

- `Student.java` - contains the Student class and its fields, constructor and getter methods.
- `Main.java` - stores ten students and uses Predicate, Function and Consumer.

## Concepts used

- **Predicate<Student>** checks whether the student's marks are 50 or above.
- **Function<Student, String>** converts a Student object into a readable string.
- **Consumer<String>** prints each filtered student's details.

## How to run

Open Terminal inside the `Assignment 1` folder and run:

```bash
javac Student.java Main.java
java Main
```

## Expected result

Only students with marks greater than or equal to 50 are printed.
