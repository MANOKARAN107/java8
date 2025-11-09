package com.async;

import com.methodreference.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/**
 * SupplyAsynDemo.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.async
 * @created Mar 15, 2025
 */
public class SupplyAsyncDemo {

    public static List<Employee> fetchEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            employees.add(new Employee("emp" + i, i));
        }
        return employees;
    }

    public List<Employee> getEmployees() throws ExecutionException, InterruptedException {
//        Executor executor = Executors.newFixedThreadPool(5);
        CompletableFuture<List<Employee>> listCompletableFuture = CompletableFuture.supplyAsync(()-> {
            System.out.println("Thread : " + Thread.currentThread().getName());
            return fetchEmployees();
        }/*, executor*/);
        return listCompletableFuture.get();
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        SupplyAsyncDemo asyncDemo = new SupplyAsyncDemo();

        List<Employee> employees = asyncDemo.getEmployees();
        System.out.println(employees.size());
    }

}
