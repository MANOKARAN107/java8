package com.datastructures.set;

/**
 * HashSetExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.set
 * @created Oct 04, 2024
 */
import java.util.HashSet;

public class HashSetExample {
    public static void main(String[] args) {
        // Creating a HashSet
        HashSet<String> set = new HashSet<>();

        // Adding elements to the HashSet
        set.add("Apple");
        set.add("Banana");
        set.add("Cherry");

        // Trying to add a duplicate element
        boolean added = set.add("Apple");  // Will return false, as "Apple" is already present
        System.out.println("Was 'Apple' added again? " + added);  // Output: false

        // Checking if an element exists in the HashSet
        boolean containsCherry = set.contains("Cherry");  // Will return true
        System.out.println("Is 'Cherry' present? " + containsCherry);  // Output: true

        // Removing an element
        set.remove("Banana");

        // Iterating over the HashSet (no guaranteed order)
        for (String item : set) {
            System.out.println(item);
        }
    }
}
