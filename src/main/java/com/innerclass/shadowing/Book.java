package com.innerclass.shadowing;

/**
 * Book.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.innerclass.shadowing
 * @created Feb 19, 2025
 */
class Book {
    String type = "Nonfiction";

    // Nested inner class
    class Biography {
        String type = "Biography";

        public void print() {
            // Print statements
            System.out.println(type);
            System.out.println(Book.this.type);
        }
    }
}

class Books {
    public static void main(String[] args) {
        Book book = new Book();
        Book.Biography bio = book.new Biography();
        bio.print();
    }
}