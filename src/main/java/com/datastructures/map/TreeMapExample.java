package com.datastructures.map;

/**
 * TreeMapExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.map
 * @created Oct 04, 2024
 */
import java.util.Comparator;
import java.util.TreeMap;

public class TreeMapExample {
    public static void main(String[] args) {
        // Creating a TreeMap
        TreeMap<Integer, String> map = new TreeMap<>();

        // Inserting key-value pairs
        map.put(3, "Apple");
        map.put(1, "Banana");
        map.put(2, "Cherry");

        // Retrieving value by key
        String value = map.get(2);  // Output: "Cherry"
        System.out.println("Key 2 has value: " + value);

        // Iterating over the TreeMap (keys are in sorted order)
        for (Integer key : map.keySet()) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }

        // Using NavigableMap methods
        System.out.println("Floor Entry for 2: " + map.floorEntry(2));  // 2=Cherry
        System.out.println("Higher Entry for 2: " + map.higherEntry(2)); // 3=Apple
    }
}
