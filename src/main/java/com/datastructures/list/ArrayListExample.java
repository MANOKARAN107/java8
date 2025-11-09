package com.datastructures.list;

/**
 * ArrayListExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.array
 * @created Sep 24, 2024
 */
import java.util.*;

public class ArrayListExample {
    public static void main(String[] args) {
        // Declaration and Initialization of ArrayList
        ArrayList<String> fruits = new ArrayList<>();

        //adding elements in the array list
        fruits.add("banana");
        fruits.add("cherry");
        fruits.add("mango");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        //accessing an element in array list
        System.out.println(fruits.get(0));

        //Modifying an element
        fruits.set(1, "orange");

        System.out.println(fruits.get(1));
        System.out.println(fruits.size());

        //removing an element
        fruits.remove("banana");
        fruits.remove(1);

        System.out.println(fruits);


        /*ArrayList<Integer> list = new ArrayList<>(5); // Initial capacity of 5
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }

        ArrayList<Integer> list = new ArrayList<>(); // Default size 10
        ArrayList<String> list = new ArrayList<>(20); // Initial size 20*/

        ArrayList<String> list = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry"));
        String[] array = list.toArray(new String[0]);

        list.set(1, "Orange");
        list.add(1, "Banana");
        System.out.println(list);
        System.out.println(list.contains("Banana"));
        Iterator iterator = list.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        list.clear();

        System.out.println(list);

        List<Integer> integerList = new ArrayList<>(Arrays.asList(1,2,3));
        System.out.println(integerList);
        integerList.remove(integerList.indexOf(1));
        integerList.remove(1);
        System.out.println(integerList);
    }
}
