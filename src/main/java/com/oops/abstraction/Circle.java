package com.oops.abstraction;

/**
 * Circle.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.abstraction
 * @created Sep 14, 2024
 */
// Sub class
public class Circle extends Shape {

    // Implementing the abstract method
    void draw() {
        System.out.println("Drawing circle");
    }

    public static void main(String[] args) {
        Shape shape = new Circle();
        shape.draw(); // Calls the implemented method
        shape.color(); // Calls the non-abstract method
    }

}
