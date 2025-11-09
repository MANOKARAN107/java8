package com.datastructures.queue;

import java.util.PriorityQueue;

/**
 * PriorityQueue.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.datastructures.queue
 * @created Oct 12, 2024
 */
public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(10);
        pq.offer(1);
        pq.offer(20);
        pq.offer(5);
        pq.offer(2);
        pq.offer(4);
        pq.offer(8);

        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());

        System.out.println(pq.peek());

        System.out.println(pq);
    }
}
