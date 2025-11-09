package com.finalexample;

/**
 * Parent.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.finalexample
 * @created Sep 14, 2024
 */
class Parent {
    final int MAX_VALUE = 100;  // Can't change value later

    final void display() {
        System.out.println("This is a final method.");
    }
}

class Child extends Parent {
    // Cannot override the final method
    // void display() { ... }  // This will cause a compile-time error
}

final class Vehicle {
    // Class code
}

// class Car extends Vehicle { ... }  // This will cause a compile-time error
