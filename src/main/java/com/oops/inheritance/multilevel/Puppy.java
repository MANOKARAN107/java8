package com.oops.inheritance.multilevel;

/**
 * Puppy.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.oops.inheritance.multilevel
 * @created Sep 17, 2024
 */
public class Puppy extends Dog{
    public static void main(String[] args) {
        Animal puppy = new Puppy();
        puppy.sound();
    }
}
