/*
Enhanced for-each loop

Simple and clean for read-only traversal.
Cannot modify the list structure while iterating.
Classic for loop (index-based)

Useful when you need the index or want to iterate in reverse.
Iterator

Allows safe removal of elements during iteration using iterator.remove().
forEach() with Lambda

Concise and modern (Java 8+).
Good for functional-style processing.
Streams API

Ideal for complex processing, filtering, and mapping.
✅ Best Practice:

Use for-each or forEach() for simple read-only traversal.
Use Iterator if you need to remove elements while iterating.
*/

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class tranvesinglist {
    public static void main(String[] args) {
        // Create and populate a list
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Mango");

        System.out.println("=== Traversing using for-each loop ===");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        System.out.println("\n=== Traversing using classic for loop (index-based) ===");
        for (int i = 0; i < fruits.size(); i++) {
            System.out.println("Index " + i + ": " + fruits.get(i));
        }

        System.out.println("\n=== Traversing using Iterator ===");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("\n=== Traversing using forEach() method with lambda ===");
        fruits.forEach(fruit -> System.out.println(fruit));

        System.out.println("\n=== Traversing using Java Streams ===");
        fruits.stream().forEach(System.out::println);
    }
}
