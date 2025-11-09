package com.async;

import com.methodreference.Employee;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

/**
 * ThenApplyDemo.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.async
 * @created Mar 15, 2025
 */
public class ThenApplyDemo {

    public CompletableFuture sendRemainderEmployees() {
        Executor executor = Executors.newFixedThreadPool(4);
        CompletableFuture listCompletableFuture = CompletableFuture.supplyAsync(() -> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            return SupplyAsyncDemo.fetchEmployees();
        }, executor).thenApplyAsync((employees) -> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            return employees.stream().filter(employee -> employee.getId() % 2 == 0).collect(Collectors.toList());
        }, executor).thenApplyAsync((employees) -> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            return employees.stream().filter(employee -> employee.getId() >= 500).collect(Collectors.toList());
        }, executor).thenApplyAsync((employees) -> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            return employees.stream().map(Employee::getName).collect(Collectors.toList());
        }, executor).thenAcceptAsync((names)-> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            names.forEach(ThenApplyDemo::sendReminder);
        }, executor);

        return listCompletableFuture;
    }

    public static void sendReminder(String name) {
        System.out.println(name);
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ThenApplyDemo applyDemo = new ThenApplyDemo();
        applyDemo.sendRemainderEmployees().get();
    }
}
