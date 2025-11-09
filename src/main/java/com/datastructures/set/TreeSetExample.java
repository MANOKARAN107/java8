package com.datastructures.set;

/**
 * TreeSetExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.set
 * @created Oct 05, 2024
 */
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        // Creating a TreeSet of integers
        TreeSet<Integer> treeSet = new TreeSet<>();

        // Adding elements to TreeSet
        treeSet.add(10);
        treeSet.add(20);
        treeSet.add(30);
        treeSet.add(40);

        // Displaying the TreeSet (sorted order)
        System.out.println("TreeSet: " + treeSet);

        // Trying to add a duplicate element
        boolean isAdded = treeSet.add(20);  // returns false, as 20 is already present
        System.out.println("Was 20 added again? " + isAdded);  // Output: false

        // Accessing elements using NavigableSet methods
        System.out.println("Lowest element: " + treeSet.first());
        System.out.println("Highest element: " + treeSet.last());

        // Accessing elements around a specific value
        System.out.println("Element just higher than 25: " + treeSet.higher(25));  // Output: 30
        System.out.println("Element just lower than 25: " + treeSet.lower(25));  // Output: 20

        // Removing an element
        treeSet.remove(30);
        System.out.println("TreeSet after removing 30: " + treeSet);
    }
}

