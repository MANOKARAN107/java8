package com.datastructures.map;

/**
 * LinkedHashMapExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.map
 * @created Sep 30, 2024
 */
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    public static void main(String[] args) {
        // Creating a LinkedHashMap with insertion-order
        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        // Inserting key-value pairs
        map.put(1, "Apple");
        map.put(2, "Banana");
        map.put(3, "Cherry");

        // Retrieving value by key
        String value = map.get(2);  // Output: "Banana"
        System.out.println("Key 2 has value: " + value);

        // Iterating over the LinkedHashMap
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // Creating a LinkedHashMap with access-order
        LinkedHashMap<Integer, String> accessOrderMap = new LinkedHashMap<>(16, 0.75f, true);

        // Inserting key-value pairs
        accessOrderMap.put(1, "Apple");
        accessOrderMap.put(2, "Banana");
        accessOrderMap.put(3, "Cherry");

        // Accessing elements
        accessOrderMap.get(1);
        accessOrderMap.get(2);

        // Iterating over the LinkedHashMap (access order)
        System.out.println("Access Order:");
        for (Map.Entry<Integer, String> entry : accessOrderMap.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }
}
