package com.generics.interfaceexample;

/**
 * Container.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.interfaceexample
 * @created Feb 11, 2025
 */
public class Container<T> implements Retriever<T>{
    private T data;

    public Container(T data) {
        this.data = data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return this.data;
    }

    @Override
    public T retrieveData() {
        return this.data;
    }
}