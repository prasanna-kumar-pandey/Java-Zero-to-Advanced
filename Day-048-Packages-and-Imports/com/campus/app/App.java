// Day 048 · Packages and Imports
// The application uses both through imports
// Compile: javac com/campus/model/Student.java com/campus/model/Department.java com/campus/app/App.java
// Main-Class: com.campus.app.App
package com.campus.app;

import com.campus.model.Department;
import com.campus.model.Student;

import static java.lang.Math.max;

public class App {
    public static void main(String[] args) {
        Department ee = new Department("Electrical Engineering");
        ee.admit(new Student("Kavya", 101, 8.7));
        ee.admit(new Student("Lakshay", 102, 7.9));
        ee.admit(new Student("Mehul", 103, 9.95));
        ee.addGraceMarks(0.1);
        double best = 0;
        for (Student s : ee.getStudents()) {
            System.out.println(s);
            best = max(best, s.getCgpa());
            // s.cgpa = 10;   error: cgpa is not public in Student; cannot be accessed from outside package
        }
        System.out.println(ee.getName() + " topper CGPA: " + best);
        System.out.println("class name: " + Student.class.getName());
    }
}
