package com.oops.polymorphism.compile;

/**
 * Calculator.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.polymorphism.compile
 * @created Sep 14, 2024
 */

// Compile-time Polymorphism (Method Overloading)
public class Calculator {

    // Method overloading
    public int add(int a , int b) {
        return a+b;
    }

    public int add(int a, int b, int c) {
        return a+b+c;
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.add(2, 2));
        System.out.println(calculator.add(2, 5, 2));
    }
}
