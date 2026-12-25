// Day 048 · Packages and Imports — A class in the same package can use package-private members
package com.campus.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private final String name;
    private final List<Student> students = new ArrayList<>();

    public Department(String name) { this.name = name; }

    public void admit(Student s) { students.add(s); }

    public void addGraceMarks(double points) {
        for (Student s : students) s.cgpa = Math.min(10, Math.round((s.cgpa + points) * 100) / 100.0);   // allowed: same package
    }

    public List<Student> getStudents() { return List.copyOf(students); }

    public String getName() { return name; }
}
