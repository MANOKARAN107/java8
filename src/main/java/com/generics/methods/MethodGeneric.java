package com.generics.methods;

/**
 * MethodGeneric.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.methods
 * @created Feb 12, 2025
 */
public class MethodGeneric {

    public <T> boolean isString(T item) {
        return item instanceof String;
    }

    public static <T> boolean isNull(T item) {
        return item == null;
    }

    public static void main(String[] args) {
        MethodGeneric methodGeneric = new MethodGeneric();

        System.out.println(methodGeneric.isString("Hello"));
        System.out.println(MethodGeneric.isNull("null"));
    }
}
