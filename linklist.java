/*
mport: java.util.LinkedList is required.
Doubly Linked List: Each node has references to both previous and next nodes.
Methods Used:
add(), addFirst(), addLast() → Insert elements.
getFirst(), getLast() → Access elements.
remove(), removeFirst(), removeLast() → Delete elements.
contains() → Search for an element.
clear() → Remove all elements.
Iteration: Can use Iterator, for-each, or for loop.
If you want, I can also show you how to implement your own LinkedList class from scratch in Java without using java.util.LinkedList.
Do you want me to prepare that custom implementation?


*/

import java.util.Iterator;
import java.util.LinkedList;

public class linklist {

    public static void main(String[] args) {
        // Create a LinkedList of Strings
        LinkedList<String> fruits = new LinkedList<>();

        // Adding elements to the LinkedList
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.addFirst("Orange"); // Add at the beginning
        fruits.addLast("Grapes");  // Add at the end

        System.out.println("Initial LinkedList: " + fruits);

        // Accessing elements
        System.out.println("First element: " + fruits.getFirst());
        System.out.println("Last element: " + fruits.getLast());

        // Removing elements safely
        if (!fruits.isEmpty()) {
            fruits.removeFirst(); // Remove first element
            fruits.removeLast();  // Remove last element
        }
        fruits.remove("Banana"); // Remove by value

        System.out.println("After removals: " + fruits);

        // Iterating through LinkedList
        System.out.println("Iterating using Iterator:");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // Checking if an element exists
        String searchItem = "Mango";
        if (fruits.contains(searchItem)) {
            System.out.println(searchItem + " is in the list.");
        } else {
            System.out.println(searchItem + " is not in the list.");
        }

        // Clearing the LinkedList
        fruits.clear();
        System.out.println("After clearing: " + fruits);
    }
}

