package com.thread;

/**
 * CountDownLatchExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread
 * @created Mar 30, 2025
 */
import java.util.concurrent.CountDownLatch;

class Worker extends Thread {
    private CountDownLatch latch;

    Worker(CountDownLatch latch) {
        this.latch = latch;
    }

    public void run() {
        System.out.println(Thread.currentThread().getName() + " is executing");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        latch.countDown();  // Decrease latch count
    }
}

public class CountDownLatchExample {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(3);

        new Worker(latch).start();
        new Worker(latch).start();
        new Worker(latch).start();

        latch.await();  // Wait for all workers to finish
        System.out.println("All workers finished execution");
    }
}
