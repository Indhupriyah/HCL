# Day 12 – Functional Programming in Java

## 1. Functional Programming

Functional programming is a programming style that focuses on using functions to perform operations.

Java introduced functional programming features in Java 8.

**Advantages:**
- Reduces unnecessary code.
- Improves readability.
- Makes code easier to maintain.
- Supports lambda expressions and functional interfaces.

## 2. Lambda Expressions

A lambda expression is a shorter way of implementing a functional interface without writing a separate class.

**Syntax:**
```java
(parameters) -> expression
```

Example:
```java
Runnable r = () -> System.out.println("Hello Java");
r.run();
```

Here, `->` is called the lambda operator.

## 3. Functional Interfaces

A functional interface is an interface that contains exactly one abstract method.

The `@FunctionalInterface` annotation is used to indicate a functional interface.

Examples:
- Runnable
- Predicate
- Function
- Consumer
- Supplier

## 4. Built-in Functional Interfaces

Java provides four commonly used functional interfaces in the `java.util.function` package.

**Predicate**
- Takes an input.
- Returns a boolean value.
- Used for checking conditions.

**Function**
- Takes an input and returns an output.
- Used for transforming values.

**Consumer**
- Takes an input but does not return anything.
- Used to perform operations on data.

**Supplier**
- Does not take any input.
- Returns a value.

### Example

```java
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        Predicate<Integer> p = n -> n > 10;
        System.out.println(p.test(15));

        Function<Integer, Integer> f = n -> n * n;
        System.out.println(f.apply(5));

        Consumer<String> c = name -> System.out.println(name);
        c.accept("Java");

        Supplier<String> s = () -> "Hello World";
        System.out.println(s.get());
    }
}
```

## 5. Method References

Method references provide a shorter way to refer to an existing method.

The `::` operator is used for method references.

Example:
```java
names.forEach(System.out::println);
```

Here, `System.out::println` refers to the existing println method.

## 6. Difference Between Functional Interfaces

| Interface | Input | Return |
|---|---|---|
| Predicate | Yes | Boolean |
| Function | Yes | Yes |
| Consumer | Yes | No |
| Supplier | No | Yes |

## 7. What I Learned

- Understood functional programming in Java.
- Learned lambda expressions and their syntax.
- Understood functional interfaces.
- Learned the uses of Predicate, Function, Consumer and Supplier.
- Understood method references and the `::` operator.

**Conclusion:** Functional programming features in Java 8 help us write shorter, cleaner and more readable code.