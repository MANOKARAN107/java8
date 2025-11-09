package com.finalstatic.example;

/**
 * Example.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.finalstatic.example
 * @created Sep 14, 2024
 */
class Example {
    // Static variable (shared by all objects)
    static int staticCounter = 0;

    // Final variable (constant, value cannot be changed)
    final int MAX_COUNT = 100;

    // Static method (can be accessed without object)
    static void incrementCounter() {
        staticCounter++;
    }

    // Final method (cannot be overridden)
    final void displayMaxCount() {
        System.out.println("Max Count: " + MAX_COUNT);
    }

    public static void main(String[] args) {
        Example.incrementCounter();  // Static method accessed via class
        System.out.println("Static Counter: " + Example.staticCounter);

        Example example = new Example();
        example.displayMaxCount();  // Final method accessed via object
    }
}

