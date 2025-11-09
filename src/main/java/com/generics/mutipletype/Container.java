package com.generics.mutipletype;

/**
 * Container.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.generics.mutipletype
 * @created Feb 12, 2025
 *
 * using extends is called Upper Bound
 */
public class Container<T extends Number, S> {
    private T item1;
    private S item2;

    public Container(T item1, S item2) {
        this.item1 = item1;
        this.item2 = item2;
    }

    public T getItem1() {
        return item1;
    }

    public void setItem1(T item1) {
        this.item1 = item1;
    }

    public S getItem2() {
        return item2;
    }

    public void setItem2(S item2) {
        this.item2 = item2;
    }

    public static <T extends Number> boolean isZero(T data) {
        return data.equals(0);
    }

    public static void main(String[] args) {
        Container<Integer, Double> container = new Container<>(2, 23.2);
        System.out.println(container.getItem1());
        System.out.println(container.getItem2());

        System.out.println(Container.isZero(0));
    }
}
