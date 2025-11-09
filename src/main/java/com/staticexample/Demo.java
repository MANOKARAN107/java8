package com.staticexample;

/**
 * Demo.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.staticexample
 * @created Sep 14, 2024
 */
class Demo {
    static int num;

    // Static block for initialization
    static {
        num = 100;
        System.out.println("Static block executed.");
    }

    public static void main(String[] args) {
        System.out.println(Demo.num);  // Output: 100
    }
}

