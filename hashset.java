/*
HashSet in Java implements the Set interface of the Collections Framework. It is used to store the unique elements, and it doesn't maintain any specific order of elements.

HashSet does not allow duplicate elements.
Uses HashMap internally which is an implementation of hash table data structure.
Also implements Serializable and Cloneable interfaces.
HashSet is not thread-safe. To make it thread-safe, synchronization is needed externally.
Does not support primitive types directly; requires wrapper classes (Integer, Character, etc.).
*/

import java.util.*;

 class GFG 
{
    public static void main(String[] args) 
    {
        // Instantiate an object of HashSet
        HashSet<Integer> hs = new HashSet<>();

      	// Adding elements 
        hs.add(1);
        hs.add( 5);
        hs.add(2);
        hs.add(1);
        hs.add( 3);
        hs.add( 4);
        hs.add( 5);

        System.out.println("HashSet Size: " + hs.size());
        System.out.println("Elements in HashSet: " + hs);
    }
}
