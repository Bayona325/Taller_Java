package com.adrian.people;

public class Student extends Person {
    public double grade;

    public Student(String name, int age, double grade) {
        super(name, age);
        this.grade = grade;
    }

    public void study() {
        System.out.println(name + " is studying.");
    }
}