# Day 9 - Exception Handling in Java

## 1. What is Exception Handling?

Exception handling is used to handle errors that occur during program execution.

It prevents the program from terminating unexpectedly and allows us to display meaningful error messages.

Example: If a user tries to divide a number by zero, Java throws an exception.

## 2. Types of Errors

1. Compile-time errors - Errors found during compilation.
2. Runtime errors - Errors that occur while the program is running.
3. Logical errors - The program runs but produces incorrect output.

## 3. try and catch

- try - Contains code that may cause an exception.
- catch - Handles the exception.

Example:

```java
public class Main {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }
    }
}
```

Output:

```text
Cannot divide by zero
```

## 4. finally Block

The finally block executes after the try-catch statement, whether an exception occurs or not (except in unusual cases where execution is terminated).

Example:

```java
public class Main {
    public static void main(String[] args) {
        try {
            int a = 10 / 2;
            System.out.println(a);
        }
        catch (Exception e) {
            System.out.println("Error occurred");
        }
        finally {
            System.out.println("Program completed");
        }
    }
}
```

Output:

```text
5
Program completed
```

## 5. throw Keyword

The throw keyword is used to explicitly throw an exception.

Example:

```java
public class Main {
    public static void main(String[] args) {
        int age = 16;

        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above");
        }

        System.out.println("Eligible");
    }
}
```

## 6. throws Keyword

The throws keyword is used in a method declaration to indicate that the method may pass an exception to its caller.

Example:

```java
import java.io.IOException;

public class Main {

    static void checkFile() throws IOException {
        throw new IOException("File not found");
    }

    public static void main(String[] args) {
        try {
            checkFile();
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Output:

```text
File not found
```

## 7. Types of Exceptions

### Checked Exceptions

Checked exceptions are checked by the compiler.

Examples:
- IOException
- SQLException
- FileNotFoundException

### Unchecked Exceptions

Unchecked exceptions occur at runtime and are not checked by the compiler.

Examples:
- ArithmeticException
- NullPointerException
- ArrayIndexOutOfBoundsException
- NumberFormatException

## 8. Custom Exception

Java allows us to create our own exception classes.

Example:

```java
class InvalidPriceException extends Exception {

    InvalidPriceException(String message) {
        super(message);
    }
}

public class Main {

    static void checkPrice(double price)
            throws InvalidPriceException {

        if (price <= 0) {
            throw new InvalidPriceException(
                "Price must be greater than zero"
            );
        }

        System.out.println("Valid price");
    }

    public static void main(String[] args) {
        try {
            checkPrice(-100);
        }
        catch (InvalidPriceException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Output:

```text
Price must be greater than zero
```

## 9. Day 9 Practice

1. Write a program to handle division by zero.
2. Use try, catch and finally.
3. Handle an ArrayIndexOutOfBoundsException.
4. Handle invalid number input.
5. Create a custom exception for invalid product prices.
6. Write a method using the throws keyword.

## What I Learned

- Exception handling prevents unexpected program termination.
- try contains code that may cause an exception.
- catch handles exceptions.
- finally is used for cleanup code.
- throw is used to explicitly throw an exception.
- throws declares exceptions that a method may pass to its caller.
- Custom exceptions help handle application-specific errors.
