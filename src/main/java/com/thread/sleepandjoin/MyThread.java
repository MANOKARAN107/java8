package com.thread.sleepandjoin;

/**
 * MyThread.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread.sleepandjoin
 * @created Sep 14, 2024
 */
class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + ": " + i);
            try {
                Thread.sleep(500);  // Pausing the thread for 500ms
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        try {
            t1.join();  // Wait for t1 to finish before starting t2
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        t2.start();
    }
}

