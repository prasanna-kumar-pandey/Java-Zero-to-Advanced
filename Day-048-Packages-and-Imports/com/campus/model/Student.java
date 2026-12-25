// Day 048 · Packages and Imports — A model package and an app package
package com.campus.model;

public class Student {
    private final String name;
    private final int roll;
    double cgpa;                        // package-private: visible only inside com.campus.model

    public Student(String name, int roll, double cgpa) {
        this.name = name;
        this.roll = roll;
        this.cgpa = cgpa;
    }

    public String getName() { return name; }
    public int getRoll() { return roll; }
    public double getCgpa() { return cgpa; }

    @Override
    public String toString() { return roll + " " + name + " (" + cgpa + ")"; }
}
