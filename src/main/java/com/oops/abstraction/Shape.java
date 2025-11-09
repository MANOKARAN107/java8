package com.oops.abstraction;

import java.util.function.Function;

/**
 * Shape.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.abstraction
 * @created Sep 14, 2024
 */
// Abstract class
abstract class Shape {
    abstract void draw(); // abstract method

    public void color() {
        System.out.println("The shape has color");
    }
}