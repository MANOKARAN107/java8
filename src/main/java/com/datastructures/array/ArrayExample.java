package com.datastructures.array;

import java.util.Arrays;

/**
 * ArrayExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.array
 * @created Sep 24, 2024
 */
public class ArrayExample {

    public static void reverse(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {

        int[] arr = {1,2,3,4}; // Inline initialization

//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }

        /*int[] arr = new int[5]; // new initialization

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
            System.out.println(arr[i]);
        }*/

        //array copy method

        /*int[] source = {1,2,3,4};

        int[] destination = new int[arr.length];

        System.arraycopy(source, 0, destination, 0, source.length);*/

        //sorting an array

        /*int[] arr = {4,3,2,1};

        Arrays.sort(arr);

        for (int i : arr) {
            System.out.println(i);
        }*/

        
        //reverse an array

        /*int[] arr = {1,2,3,4};
        
        reverse(arr);

        for (int i : arr) {
            System.out.println(i);
        }*/

    }
}
