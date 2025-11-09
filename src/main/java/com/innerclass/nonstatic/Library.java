package com.innerclass.nonstatic;

/**
 * Library.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.innerclass.nonstatic
 * @created Feb 19, 2025
 */
public class Library {
    private String objType;
    private String objName;

    public Library(String objType, String objName) {
        this.objType = objType;
        this.objName = objName;
    }

    public String getObjType() {
        return objType;
    }

    public void setObjType(String objType) {
        this.objType = objType;
    }

    public String getObjName() {
        return objName;
    }

    public void setObjName(String objName) {
        this.objName = objName;
    }

    @Override
    public String toString() {
        return "Library{" +
                "objType='" + objType + '\'' +
                ", objName='" + objName + '\'' +
                '}';
    }

    class Book {
        private String description;

        public void setDescription() {
            if (Library.this.objType.equals("book")) {
                if (Library.this.objName.equals("fiction")) {
                    this.description = "Literature that is imaginary.";
                } else {
                    this.description = "Factual stories/accounts based on true events.";
                }
            } else {
                this.description = "Not a book";
            }
        }

        public String getDescription() {
            return description;
        }
    }

    public static void main(String[] args) {
        Library library = new Library("book", "fiction");

        Library.Book book1 = library.new Book();
        book1.setDescription();

        Library library1 = new Library("book", "nonfiction");

        Library.Book book2 = library1.new Book();
        book2.setDescription();

        System.out.println(book1.getDescription());
        System.out.println(book2.getDescription());
    }
}
