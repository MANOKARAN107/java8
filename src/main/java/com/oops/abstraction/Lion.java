package com.oops.abstraction;

/**
 * Lion.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.abstraction
 * @created Sep 14, 2024
 */
public class Lion implements Animal {

    @Override
    public void eat() {
        System.out.println("Lion is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Lion is sleeping");
    }

    public static void main(String[] args) {
        Animal animal = new Lion();
        animal.eat();
        animal.sleep();
    }
}
