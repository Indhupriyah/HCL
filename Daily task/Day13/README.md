# Day 13 – Streams API in Java

## 1. Introduction to Streams API

Streams API was introduced in Java 8.

It is used to process collections of data in a simple and readable way.

It helps perform operations like filtering, sorting and collecting data without writing lengthy loops.

**Advantages:**
- Reduces code.
- Makes data processing easier.
- Supports functional programming.
- Allows sequential and parallel processing.

## 2. Creating a Stream

A stream can be created from a collection using the `stream()` method.

Example:

```java
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ram", "Sam", "John");

        names.stream().forEach(System.out::println);
    }
}
```

## 3. Intermediate Operations

Intermediate operations are used to process or modify stream data.

They return another stream, so multiple operations can be connected.

Common intermediate operations:

- **filter()** – Selects elements based on a condition.
- **map()** – Converts each element into another value.
- **sorted()** – Sorts the elements.
- **distinct()** – Removes duplicate elements.
- **limit()** – Restricts the number of elements.
- **skip()** – Skips a specified number of elements.

## 4. Terminal Operations

Terminal operations complete the stream processing and produce a result.

Common terminal operations:

- **forEach()** – Performs an action on each element.
- **collect()** – Collects the processed elements.
- **count()** – Returns the number of elements.
- **reduce()** – Combines elements into a single result.
- **anyMatch()** – Checks whether any element matches a condition.
- **findFirst()** – Returns the first element.

## 5. Collectors API

Collectors API is used with the `collect()` method to collect stream results.

It is available in the `java.util.stream.Collectors` class.

Common methods:

- `Collectors.toList()` – Collects elements into a List.
- `Collectors.toSet()` – Collects elements into a Set.
- `Collectors.joining()` – Joins strings.
- `Collectors.counting()` – Counts the elements.
- `Collectors.groupingBy()` – Groups elements based on a condition or property.

Example:

```java
import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

        List<Integer> result = numbers.stream()
                .filter(n -> n > 20)
                .collect(Collectors.toList());

        System.out.println(result);
    }
}
```

Output:
```text
[30, 40, 50]
```

## 6. Parallel Streams

Parallel streams allow data to be processed using multiple threads.

They can improve performance when processing large amounts of data, depending on the task.

A parallel stream can be created using `parallelStream()`.

Example:

```java
numbers.parallelStream().forEach(System.out::println);
```

**Difference:**

| Sequential Stream | Parallel Stream |
|---|---|
| Processes one element at a time | Can process multiple elements simultaneously |
| Uses one processing thread | Uses multiple threads |
| Easier to control order | Execution order is not guaranteed |
| Suitable for many normal tasks | Can help with large independent tasks |

Parallel streams are not always faster. For small collections, their overhead may reduce performance.

## 7. What I Learned

- Understood the basics of Streams API.
- Learned how to create streams from collections.
- Understood intermediate and terminal operations.
- Learned how to use the Collectors API.
- Understood the difference between sequential and parallel streams.

**Conclusion:** Streams API makes it easier to process collection data using filtering, mapping, sorting and collecting operations.