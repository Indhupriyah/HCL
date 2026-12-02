# Day 15 – Concurrency Essentials in Java

## 1. Introduction to Concurrency

Concurrency means executing multiple tasks during the same period of time.

Java supports concurrency using threads. It helps applications handle multiple operations efficiently without waiting for each task to finish one by one.

**Advantages:**
- Improves application responsiveness.
- Helps perform multiple tasks.
- Makes better use of system resources.
- Useful for background operations.

## 2. Callable Interface

Callable is an interface in Java used to execute tasks that return a result.

It is similar to Runnable, but there are some differences.

**Features:**
- Available in the `java.util.concurrent` package.
- Uses the `call()` method.
- Can return a value.
- Can throw checked exceptions.

## 3. Future Interface

Future represents the result of an asynchronous task.

The result may not be available immediately because the task may still be running.

**Common methods:**
- `get()` – Retrieves the result and waits if necessary.
- `isDone()` – Checks whether the task is completed.
- `isCancelled()` – Checks whether the task was cancelled.
- `cancel()` – Attempts to cancel the task.

## 4. CompletableFuture

CompletableFuture was introduced in Java 8.

It is used to perform asynchronous operations and handle their results.

It provides more features than Future, such as combining tasks, chaining operations and handling exceptions.

**Common methods:**
- `runAsync()` – Executes a task asynchronously without returning a result.
- `supplyAsync()` – Executes a task asynchronously and returns a result.
- `thenApply()` – Processes the result of a previous task.
- `thenAccept()` – Performs an action using the result.
- `thenCombine()` – Combines the results of two tasks.
- `exceptionally()` – Handles exceptions.

## 5. Asynchronous Programming

Asynchronous programming allows a task to run without making the calling thread wait for its completion.

For example, an application can download data in the background while the user continues using the application.

**When to use asynchronous programming:**
- API calls.
- File downloads.
- Background processing.
- Database operations.
- Tasks that take more time to complete.

## 6. Difference Between Callable, Future and CompletableFuture

| Callable | Future | CompletableFuture |
|---|---|---|
| Represents a task | Represents a result | Represents an asynchronous computation |
| Uses call() | Uses get() | Supports chaining operations |
| Can return a value | Retrieves the result | Supports combining tasks |
| Defines a task | Tracks task completion | Manages asynchronous workflows |

## 7. What I Learned

- Understood the basics of concurrency in Java.
- Learned about the Callable interface.
- Understood how Future retrieves task results.
- Learned the basics of CompletableFuture.
- Understood asynchronous programming and its applications.

**Conclusion:** Java concurrency features help execute tasks efficiently and build responsive applications.