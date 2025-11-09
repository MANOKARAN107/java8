package com.thread.synchroization;

/**
 * Counter.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread.synchroization
 * @created Sep 14, 2024
 */
class Counter {
    private int count = 0;

    // Synchronized method to avoid race conditions
    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

class MyThread extends Thread {
    Counter counter;

    MyThread(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }

    public static void main(String[] args) {
        Counter counter = new Counter();

        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final count: " + counter.getCount());  // Should be 2000
    }
}