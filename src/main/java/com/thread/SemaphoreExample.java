package com.thread;

/**
 * SemaphoreExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread
 * @created Mar 30, 2025
 */
import java.util.concurrent.Semaphore;

class SharedResource {
    private Semaphore semaphore = new Semaphore(2);  // Allow 2 threads at a time

    public void accessResource(String threadName) {
        try {
            semaphore.acquire();
            System.out.println(threadName + " accessing resource...");
            Thread.sleep(2000);
            System.out.println(threadName + " finished.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            semaphore.release();
        }
    }
}

public class SemaphoreExample {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        for (int i = 1; i <= 5; i++) {
            final int threadId = i;
            new Thread(() -> resource.accessResource("Thread " + threadId)).start();
        }
    }
}
