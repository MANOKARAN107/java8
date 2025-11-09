package com.oops.polymorphism.runtime;

/**
 * Cat.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.polymorphism.runtime
 * @created Sep 14, 2024
 */
public class Cat extends Animal {

    @Override
    public void sound() {
        System.out.println("Cat meows");
    }

    public static void main(String[] args) {
        Animal animal = new Cat(); // polymorphism
        animal.sound(); // calls the overridden method in the Cat class
    }
}
