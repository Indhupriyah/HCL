# Day 10 - File Handling in Java

## 1. Introduction

File handling in Java is used to create, read, write and delete files.

It helps us store data permanently instead of storing it only in program memory.

For example, in a Student Second-Hand Marketplace, product details can be stored in a file.

## 2. File Class

The File class belongs to the `java.io` package.

It is used to create files and get information about them.

Some important methods:

- `createNewFile()` - Creates a new file.
- `exists()` - Checks whether a file exists.
- `getName()` - Returns the file name.
- `length()` - Returns the file size.
- `delete()` - Deletes a file.

## 3. Writing into a File

FileWriter is used to write text into a file.

Example:

```java
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("products.txt");

            writer.write("Java Book - Rs.250");
            writer.close();

            System.out.println("Data saved successfully");
        }
        catch (IOException e) {
            System.out.println("Error while writing");
        }
    }
}
```

Note: FileWriter overwrites existing content by default. To append data, use `new FileWriter("products.txt", true)`.

## 4. Reading a File

FileReader is used to read characters from a file.

BufferedReader can read text line by line.

Important methods:

- `read()` - Reads a character.
- `readLine()` - Reads one complete line.
- `close()` - Closes the file.

## 5. Appending Data

Appending means adding new content without deleting the existing content.

FileWriter supports appending through its second boolean parameter.

- `true` - Appends data.
- `false` - Overwrites existing data.

## 6. Types of File Handling Classes

| Class | Purpose |
|---|---|
| File | Creates and manages files |
| FileWriter | Writes character data |
| FileReader | Reads character data |
| BufferedWriter | Writes text efficiently |
| BufferedReader | Reads text line by line |
| PrintWriter | Writes formatted text |

## 7. Exception Handling in File Handling

File operations may cause errors such as:

- File not found.
- Permission denied.
- Unable to read or write a file.

These errors can be handled using `IOException` and try-catch blocks.

## 8. Uses in Student Second-Hand Marketplace

File handling can be used to:

- Store product details.
- Save student information.
- Maintain simple records.
- Read previously saved data.

For a real marketplace application, MySQL will be more suitable for managing structured product and user data.

## 9. Day 10 Practice

1. Create a file named `products.txt`.
2. Write product names and prices into it.
3. Read and display the file contents.
4. Append a new product to the file.
5. Check whether the file exists.
6. Try handling a file-related exception.

## What I Learned

- File handling is used to store data permanently.
- File class manages files.
- FileWriter writes data into files.
- FileReader reads data from files.
- BufferedReader reads data line by line.
- Appending adds content without removing existing data.
- IOException handles file-related errors.
