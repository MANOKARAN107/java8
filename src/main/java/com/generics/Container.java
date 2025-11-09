package com.generics;

/**
 * Container.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics
 * @created Feb 11, 2025
 *
 *
 * T is changed to object by default by JVM that process is called type erasure
 *
 */
public class Container<T> {
    private T data;

    private Container(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public static void main(String[] args) {
        Container<String> container = new Container<>("Manokaran");
        Book book = new Book("Rich Dad Poor Dad");

        Container<Book> bookContainer = new Container<>(book);

        Container container1 = new Container<>("Other");
        String data = (String) container1.getData();
        System.out.println(data);

        System.out.println(container.getData());
        System.out.println(bookContainer.getData());
    }
}
