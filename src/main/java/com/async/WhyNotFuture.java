package com.async;

import java.util.concurrent.*;
import java.util.stream.IntStream;

/**
 * WhyNotFuture.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.async
 * @created Mar 14, 2025
 */
public class WhyNotFuture {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        Executor service = Executors.newFixedThreadPool(10);

        /*Future<List<Integer>> future = service.submit(() -> {
            System.out.println("Thread : " + Thread.currentThread().getName());
//            delay(1);
            return Arrays.asList(2, 4, 4, 1, 5, 0, 10);
        });

        System.out.println("Future getting...");
        List<Integer> integers = future.get();
        System.out.println("integers : " + integers);
        service.shutdown();*/
        // There is no way to complete the task forcefully without delay.

       /* Future<List<Integer>> future2 = service.submit(() -> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            delay(1);
            return Arrays.asList(2, 4, 4, 1, 5, 0, 10);
        });*/

        // There is no way to combine the threads like future + future1 or something like this



       /* CompletableFuture<String> completableFuture = new CompletableFuture<>();
        String s = completableFuture.get();
//        System.out.println(s);
        completableFuture.complete("dummy string...."); // Can be used
//        System.out.println(s);*/

       completableFutureVoidExample();

       completableFutureWithExecutor();

    }

    private static void delay(int min) {
        try {
            TimeUnit.MINUTES.sleep(min);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Void completableFutureVoidExample() throws ExecutionException, InterruptedException {
        CompletableFuture<Void> voidCompletableFuture = CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep(3000);
                System.out.println("Thread : " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        return voidCompletableFuture.get();
    }

    private static Void completableFutureWithExecutor() throws ExecutionException, InterruptedException {
        Executor executor = Executors.newFixedThreadPool(5);
        CompletableFuture<Void> voidCompletableFuture = CompletableFuture.runAsync(() -> {
            try {
                Thread.sleep(3000);
                System.out.println("Thread : " + Thread.currentThread().getName());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, executor);
        return voidCompletableFuture.get();
    }
}
