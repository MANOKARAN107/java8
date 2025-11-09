package com.datastructures.queue;

/**
 * DequeExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.queue
 * @created Oct 22, 2024
 */
import java.util.Deque;
import java.util.ArrayDeque;

public class DequeExample {
    public static void main(String[] args) {
        // Creating a Deque using ArrayDeque
        Deque<String> deque = new ArrayDeque<>();

        // Adding elements at both ends
        deque.addFirst("Front-1");
        deque.addLast("Back-1");
        deque.addFirst("Front-2");
        deque.addLast("Back-2");

        // Viewing the front and back elements
        System.out.println("Front Element: " + deque.peekFirst());  // Output: Front-2
        System.out.println("Back Element: " + deque.peekLast());    // Output: Back-2

        // Removing elements from both ends
        System.out.println("Removed from Front: " + deque.pollFirst());  // Output: Front-2
        System.out.println("Removed from Back: " + deque.pollLast());    // Output: Back-2

        // Viewing the current state of the Deque
        System.out.println("Deque after removals: " + deque);  // Output: [Front-1, Back-1]
    }
}
