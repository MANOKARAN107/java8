package com.thread;

/**
 * MyRunnable.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread
 * @created Sep 14, 2024
 */
// Creating a thread by implementing the Runnable interface
class MyRunnable implements Runnable {
    @Override
    public void run() {
        // Code to be executed in this thread
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable Thread: " + i);
            try {
                Thread.sleep(1000);  // Pausing the thread for 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        MyRunnable myRunnable = new MyRunnable();
        Thread thread = new Thread(myRunnable);
        thread.start();
    }
}


