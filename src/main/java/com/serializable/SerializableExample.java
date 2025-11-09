package com.serializable;

import java.io.*;

/**
 * SerializableExample.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.serializable
 * @created Feb 08, 2025
 */
public class SerializableExample {

    public static void main(String[] args) {

        Student student1 = new Student("Manokaran", 23, true, new Department("CSE"));
        Student student2 = new Student("Karunakaran", 25, false, new Department("COMMERCE"));

        try {
            FileOutputStream fileOutputStream = new FileOutputStream("students.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

            objectOutputStream.writeObject(student1);
            objectOutputStream.writeObject(student2);

            FileInputStream fileInputStream = new FileInputStream("students.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

            Student object1 = (Student) objectInputStream.readObject();
            Student object2 = (Student) objectInputStream.readObject();
            System.out.println(object1);
            System.out.println(object2);
            System.out.println("============================");
            System.out.println(student1);
            System.out.println(student2);
        } catch (Exception e) {
            System.out.println(e);
        }

    }

}
