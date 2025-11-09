package com.thread;

/**
 * MyThread.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread
 * @created Sep 14, 2024
 */
// Creating a thread by extending the Thread class
class MyThread extends Thread {
    @Override
    public void run() {
        // Code to be executed in this thread
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread: " + i);
            try {
                Thread.sleep(1000);  // Pausing the thread for 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        myThread.start();
        System.out.println("Called the thread....");
    }
}
