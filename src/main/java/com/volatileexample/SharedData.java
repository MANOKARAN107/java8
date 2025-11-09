package com.volatileexample;

/**
 * SharedData.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.volatileexample
 * @created Sep 14, 2024
 */
class SharedData {
//    boolean flag = false;

    volatile boolean flag = false; // fixing it with volatile

    public void setFlagTrue() {
        flag = true;
    }
}

class MyThread extends Thread {
    SharedData sharedData;

    MyThread(SharedData sharedData) {
        this.sharedData = sharedData;
    }

    @Override
    public void run() {
        while (!sharedData.flag) {
            // Waiting for flag to be true, but may read stale value
        }
        System.out.println("Flag is now true, exiting loop.");
    }

    public static void main(String[] args) throws InterruptedException {
        SharedData sharedData = new SharedData();
        MyThread t = new MyThread(sharedData);
        t.start();

        Thread.sleep(1000);  // Simulate some work
        sharedData.setFlagTrue();  // Main thread sets flag to true
    }
}


