# Day 14 – Optional & Date/Time in Java

## 1. Optional Class

Optional is a class introduced in Java 8.

It is used to handle situations where a value may or may not be present.

It helps avoid NullPointerException by providing methods to check whether a value exists.

**Advantages:**
- Reduces null-related errors.
- Makes code easier to understand.
- Helps handle missing values safely.

### Common Optional Methods

- `Optional.of()` – Creates an Optional with a non-null value.
- `Optional.ofNullable()` – Creates an Optional that may contain a null value.
- `Optional.empty()` – Creates an empty Optional.
- `isPresent()` – Checks whether a value is available.
- `orElse()` – Returns a default value if the Optional is empty.
- `orElseThrow()` – Throws an exception if the value is not available.
- `ifPresent()` – Executes an action if a value is present.

### Example

```java
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        String name = null;

        Optional<String> result = Optional.ofNullable(name);

        System.out.println(result.orElse("No name found"));
    }
}
```

Output:
```text
No name found
```

## 2. Date and Time API

Java 8 introduced the `java.time` package to handle dates and times more easily.

Earlier, Java used classes like Date and Calendar.

The new Date and Time API is easier to use and provides immutable date and time objects.

### Important Classes

- **LocalDate** – Used to represent a date (year, month and day).
- **LocalTime** – Used to represent time (hours, minutes and seconds).
- **LocalDateTime** – Used to represent both date and time.
- **ZonedDateTime** – Used to represent date and time with a time zone.
- **Period** – Used to calculate the difference between dates.
- **Duration** – Used to calculate the difference between times.

### Example

```java
import java.time.*;

public class Main {
    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();

        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Date and Time: " + dateTime);
    }
}
```

## 3. Common Date and Time Methods

| Method | Purpose |
|---|---|
| `now()` | Gets the current date or time |
| `of()` | Creates a date or time with given values |
| `plusDays()` | Adds days |
| `minusDays()` | Subtracts days |
| `plusMonths()` | Adds months |
| `getYear()` | Returns the year |
| `getMonth()` | Returns the month |
| `isBefore()` | Checks whether a date is earlier |
| `isAfter()` | Checks whether a date is later |

## 4. Period and Duration

**Period**
- Used to calculate the difference between two dates.
- Measures years, months and days.

**Duration**
- Used to calculate the difference between two times.
- Measures hours, minutes and seconds.

## 5. Difference Between Optional and Date/Time API

| Optional | Date/Time API |
|---|---|
| Handles missing values | Handles dates and times |
| Helps avoid null-related errors | Helps manage date and time operations |
| Available in `java.util` | Available in `java.time` |

## 6. What I Learned

- Understood the purpose of the Optional class.
- Learned how to handle null values using Optional.
- Learned about LocalDate, LocalTime and LocalDateTime.
- Understood commonly used date and time methods.
- Learned the difference between Period and Duration.

**Conclusion:** Optional helps handle missing values safely, while the Java Date and Time API makes date and time operations easier.