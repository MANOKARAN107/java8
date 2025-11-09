package com.staticexample;

/**
 * Counter.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.staticexample
 * @created Sep 14, 2024
 */
class Counter {
    static int count = 0;  // Shared across all objects

    Counter() {
        count++;
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        System.out.println(Counter.count);  // Output: 2
    }
}


