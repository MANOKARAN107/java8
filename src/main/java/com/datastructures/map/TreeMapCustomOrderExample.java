package com.datastructures.map;

/**
 * TreeMapCustomOrderExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.map
 * @created Oct 04, 2024
 */
import java.util.TreeMap;
import java.util.Comparator;

public class TreeMapCustomOrderExample {
    public static void main(String[] args) {
        // Creating a TreeMap with reverse order comparator
        TreeMap<Integer, String> map = new TreeMap<>(Comparator.reverseOrder());

        // Inserting key-value pairs
        map.put(3, "Apple");
        map.put(1, "Banana");
        map.put(2, "Cherry");

        // Iterating over the TreeMap (keys are in reverse order)
        for (Integer key : map.keySet()) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }
    }
}
