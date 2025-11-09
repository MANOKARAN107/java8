package com.generics.interfaceexample;

/**
 * Book.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.interfaceexample
 * @created Feb 11, 2025
 */
public class Book implements Retriever<String>{
    private String name;

    public Book(String name) {
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public String retrieveData() {
        return this.name;
    }

    @Override
    public String toString() {
        return "Book{" +
                "name='" + name + '\'' +
                '}';
    }

    public static void main(String[] args) {
        int myNumber = 24;
        String bookName = "Rich Dad Poor Dad!";

        Retriever<Integer> containerRetriever = new Container<>(myNumber);
        Retriever<String> bookRetriever = new Book(bookName);
        Retriever<Book> bookRetriever1 = new Container<>(new Book(bookName));

        System.out.println(containerRetriever.retrieveData());
        System.out.println(bookRetriever.retrieveData());
        System.out.println(bookRetriever1.retrieveData());

    }
}