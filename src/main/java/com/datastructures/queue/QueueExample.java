package com.datastructures.queue;

import java.util.LinkedList;
import java.util.Queue;

/**
 * QueueExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.queue
 * @created Oct 12, 2024
 */
public class QueueExample {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println(queue);

        System.out.println(queue.peek());
        System.out.println(queue.poll());
        System.out.println(queue.poll());
        System.out.println(queue.peek());
        System.out.println(queue);
        System.out.println(queue.isEmpty());
        System.out.println(queue.poll());
        System.out.println(queue.isEmpty());
        System.out.println(queue.poll());
    }
}
