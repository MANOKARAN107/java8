package com.datastructures.map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMapExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.map
 * @created Sep 30, 2024
 */
public class HashMapExample {

    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("manokaran", "23");
        map.put("karunakaran", "25");
        map.put("manibharathi", "22");

        System.out.println(map);

        System.out.println(map.get("manokaran"));

        System.out.println(map.containsKey("manokaran"));

        System.out.println(map.containsValue("23"));

        System.out.println(map.getOrDefault("karan", "25"));

        map.remove("karunakaran");

        System.out.println(map);

        for(Map.Entry key : map.entrySet()) {
            System.out.println(key.getKey());
            System.out.println(key.getValue());
        }

    }
}
