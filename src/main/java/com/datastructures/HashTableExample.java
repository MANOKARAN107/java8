package com.datastructures;

/**
 * HashTableExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures
 * @created Oct 05, 2024
 */
import java.util.Hashtable;
import java.util.Queue;
import java.util.Stack;

public class HashTableExample {
    public static void main(String[] args) {
        // Creating a Hashtable
        Hashtable<String, Integer> hashtable = new Hashtable<>();

        // Adding key-value pairs to the Hashtable
        hashtable.put("John", 25);
        hashtable.put("Jane", 30);
        hashtable.put("Tom", 40);

        // Retrieving a value from the Hashtable
        System.out.println("John's age: " + hashtable.get("John"));

        // Trying to add a null key or value (this will throw a NullPointerException)
        // hashtable.put(null, 35);  // Throws NullPointerException
        // hashtable.put("Alice", null);  // Throws NullPointerException

        // Removing a key-value pair
        hashtable.remove("Tom");

        // Displaying the Hashtable
        System.out.println("Hashtable: " + hashtable);
    }
}

