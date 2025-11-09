package com.stream;

import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

/**
 * Student.java
 *
 * @author Manokaran E (manokarane@nmsworks.co.in)
 * @module com.stream
 * @created Sep 23, 2024
 */
public class Student {

    private int id;

    private String firstName;

    private String lastName;

    private int rank;

    private String dept;

    private List<String> contacts;

    private int age;

    public Student(int id, String firstName, String lastName, int rank, String dept, List<String> contacts, int age) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.rank = rank;
        this.dept = dept;
        this.contacts = contacts;
        this.age = age;
    }

    public Student() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public List<String> getContacts() {
        return contacts;
    }

    public void setContacts(List<String> contacts) {
        this.contacts = contacts;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id &&
                rank == student.rank &&
                Objects.equals(firstName, student.firstName) &&
                Objects.equals(lastName, student.lastName) &&
                Objects.equals(dept, student.dept) &&
                Objects.equals(contacts, student.contacts) &&
                Objects.equals(age, student.age);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, rank, dept, contacts, age);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", rank=" + rank +
                ", dept='" + dept + '\'' +
                ", contacts=" + contacts +
                ", age=" + age +
                '}';
    }
}
