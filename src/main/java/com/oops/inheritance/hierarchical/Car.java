package com.oops.inheritance.hierarchical;

/**
 * Car.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.inheritance.hierarchical
 * @created Sep 17, 2024
 */
public class Car extends Vehicle {
    @Override
    void accelerate() {
        System.out.println("Car accelerating");
    }

    public static void main(String[] args) {
        Vehicle vehicle = new Car();
        vehicle.accelerate();
    }
}
