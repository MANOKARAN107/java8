package com.staticexample;

/**
 * MathUtils.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.staticexample
 * @created Sep 14, 2024
 */
class MathUtils {
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // Calling static method without creating an object
        System.out.println(MathUtils.add(5, 3));  // Output: 8
    }
}


