package com.thread;

import java.util.concurrent.*;

/**
 * ConcurrencyExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.thread
 * @created Feb 22, 2025
 */

public class ConcurrencyExample {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        // Use Callable to return a value
        Future<String> userName = executorService.submit(fetchUserName());
        Future<String> userID = executorService.submit(fetchUserID());
        Future<String> orderNumber = executorService.submit(fetchOrderNumber());

        try {
            // Get results from the completed tasks
            String result1 = userName.get();
            String result2 = userID.get();
            String result3 = orderNumber.get();
            System.out.println(result1 + " " + result2 + " " + result3);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        // Shutdown the executor service
        executorService.shutdown();
    }

    // Correct return type: Callable<String>
    private static Callable<String> fetchUserName() {
        return () -> {
            System.out.println("Fetching username...");
            return "Username123";
        };
    }

    private static Callable<String> fetchUserID() {
        return () -> {
            System.out.println("Fetching user ID...");
            return "UserID456";
        };
    }

    private static Callable<String> fetchOrderNumber() {
        return () -> {
            System.out.println("Fetching order number...");
            return "Order789";
        };
    }
}
