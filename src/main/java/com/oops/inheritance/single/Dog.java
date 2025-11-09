package com.oops.inheritance.single;

/**
 * Dog.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.inheritance
 * @created Sep 14, 2024
 */
public class Dog extends Animal{

    public void sound(){
        System.out.println("This is a dog sound");
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        Animal animal = new Animal();
        animal.sound();
    }
}
