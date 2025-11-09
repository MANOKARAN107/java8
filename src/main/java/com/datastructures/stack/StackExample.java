package com.datastructures.stack;

/**
 * StackExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.stack
 * @created Oct 07, 2024
 */
import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        // Creating a Stack
        Stack<Integer> stack = new Stack<>();

        // Pushing elements onto the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Checking the top element without removing it
        System.out.println("Top element: " + stack.peek());  // Output: 30

        // Popping elements from the stack
        System.out.println("Popped element: " + stack.pop());  // Output: 30
        System.out.println("Top element after pop: " + stack.peek());  // Output: 20

        // Checking if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());  // Output: false

        // Searching for an element in the stack
        int position = stack.search(10);
        if (position != -1) {
            System.out.println("Element 10 found at position: " + position);
        } else {
            System.out.println("Element not found");
        }

        // Checking the final state of the stack
        System.out.println("Stack: " + stack);  // Output: [10, 20]
    }
}

