package com.oops.inheritance.hierarchical;

/**
 * Dog.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.inheritance.hierarchical
 * @created Sep 17, 2024
 */
public class Bike extends Vehicle {
    public static void main(String[] args) {
        Vehicle vehicle = new Bike();
        vehicle.accelerate();
    }
}
