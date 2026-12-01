# Day 8 - Java Collections Framework (Part 2)

## 1. Set in Java

Set is used to store unique elements. It does not allow duplicate values.

### HashSet

- Does not maintain insertion order.
- Does not allow duplicates.

Example:

```java
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        HashSet<String> items = new HashSet<>();

        items.add("Book");
        items.add("Bag");
        items.add("Laptop");
        items.add("Book");

        System.out.println(items);
    }
}
```

## 2. Map in Java

Map stores data in key-value pairs. Each key must be unique.

Example:

```java
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, String> products = new HashMap<>();

        products.put(101, "Java Book");
        products.put(102, "Laptop");
        products.put(103, "Bag");

        System.out.println(products);

        System.out.println(products.get(101));
    }
}
```

Output:

```text
Java Book
```

Some important methods:

- put() - Adds data.
- get() - Gets a value using a key.
- remove() - Removes an entry.
- containsKey() - Checks whether a key exists.
- size() - Returns the number of entries.

## 3. Queue in Java

Queue follows FIFO (First In First Out).

The element added first will be removed first.

Example:

```java
import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        Queue<String> students = new LinkedList<>();

        students.add("Student 1");
        students.add("Student 2");
        students.add("Student 3");

        System.out.println(students);

        students.poll();

        System.out.println(students);
    }
}
```

Output:

```text
[Student 1, Student 2, Student 3]
[Student 2, Student 3]
```

Important methods:

- add() - Adds an element.
- peek() - Views the first element.
- poll() - Removes the first element.

## 4. Iterator

Iterator is used to access elements one by one from a collection.

Important methods:

- hasNext() - Checks whether the next element exists.
- next() - Returns the next element.
- remove() - Removes the current element.

Example:

```java
import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> items = new ArrayList<>();

        items.add("Book");
        items.add("Bag");
        items.add("Laptop");

        Iterator<String> it = items.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}
```

## 5. Comparable

Comparable is used to sort objects based on a natural ordering.

It uses the compareTo() method.

Example:

```java
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> prices = new ArrayList<>();

        prices.add(500);
        prices.add(200);
        prices.add(800);

        Collections.sort(prices);

        System.out.println(prices);
    }
}
```

Output:

```text
[200, 500, 800]
```

## 6. Comparator

Comparator is used to define custom sorting logic.

Example:

```java
import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> items = new ArrayList<>();

        items.add("Laptop");
        items.add("Book");
        items.add("Bag");

        items.sort(Comparator.reverseOrder());

        System.out.println(items);
    }
}
```

Output:

```text
[Laptop, Book, Bag]
```

## 7. Day 8 Practice

1. Create a HashSet and add some product names.
2. Try adding duplicate values.
3. Create a HashMap to store product IDs and names.
4. Retrieve a product using its ID.
5. Create a Queue to manage student enquiries.
6. Use Iterator to display collection elements.
7. Sort product prices using Collections.sort().

## What I Learned

- Set stores unique elements.
- Map stores data as key-value pairs.
- Queue follows FIFO.
- Iterator helps to access collection elements.
- Comparable is used for natural sorting.
- Comparator is used for custom sorting.

