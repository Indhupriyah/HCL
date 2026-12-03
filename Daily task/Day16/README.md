# Day 16 – Java 9 to Java 21 Key Features

## 1. Introduction

Java has introduced many features from Java 9 to Java 21 to make programming easier, improve readability and reduce unnecessary code.

Today I learned some important features introduced in these versions.

## 2. var Keyword

The var keyword was introduced in Java 10.

It allows the compiler to identify the data type of a local variable from the value assigned to it.

**Advantages:**
- Reduces repeated type declarations.
- Makes code shorter.
- The variable still has a fixed type decided by the compiler.

**Note:** var can be used for local variables when an initial value is provided. It does not make Java a dynamically typed language.

## 3. Switch Expressions

Switch expressions were finalized in Java 14.

They allow switch to return a value. They also provide a shorter way to write multiple cases.

**Advantages:**
- Makes switch statements easier to read.
- Reduces repeated break statements.
- Helps avoid accidental fall-through between cases.

## 4. Text Blocks

Text blocks were finalized in Java 15.

They make it easier to write multi-line strings without adding many escape characters or joining separate lines.

**Uses:**
- Writing SQL queries.
- Creating JSON or HTML text.
- Storing multi-line messages.

## 5. Records

Records were finalized in Java 16.

A record is a special type of class used to store data. Java automatically provides common methods such as a constructor, accessor methods, equals(), hashCode() and toString().

**Advantages:**
- Reduces boilerplate code.
- Useful for data carrier objects.
- Record components are final, so records are intended to be shallowly immutable.

## 6. Sealed Classes

Sealed classes were finalized in Java 17.

They allow a class or interface to control which other classes can extend or implement it.

**Advantages:**
- Restricts inheritance to permitted classes.
- Makes class hierarchies easier to understand.
- Helps maintain better control over application design.

## 7. Pattern Matching

Pattern matching makes it easier to check an object's type and use it without writing extra type-casting code.

Important improvements include:
- Pattern matching for instanceof was finalized in Java 16.
- Pattern matching for switch was finalized in Java 21.

**Advantages:**
- Reduces unnecessary type casting.
- Makes conditional logic clearer.
- Improves readability when checking different object types.

## 8. Summary of Features

| Feature | Java Version |
|---|---|
| var keyword | Java 10 |
| Switch expressions | Java 14 |
| Text blocks | Java 15 |
| Records | Java 16 |
| Pattern matching for instanceof | Java 16 |
| Sealed classes | Java 17 |
| Pattern matching for switch | Java 21 |

## 9. What I Learned

- Learned how the var keyword reduces repeated type declarations.
- Understood how switch expressions return values.
- Learned how text blocks simplify multi-line strings.
- Understood the purpose of records for storing data.
- Learned how sealed classes control inheritance.
- Understood how pattern matching reduces type-casting code.

**Conclusion:** Modern Java features help write cleaner, shorter and more readable code while providing better control over application design.
