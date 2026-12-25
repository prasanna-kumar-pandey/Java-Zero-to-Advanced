// Day 003 · Your First Program: Structure of a Java Program
// A program with all the usual parts
// Run: java Example1.java        (or: javac Example1.java && java Example1)
/*
 * Program : Welcome message
 * Author  : Prasanna Kumar Pandey
 */
import java.time.LocalDate;            // an import

public class Example1 {
    static final String COLLEGE = "NIT Kurukshetra";     // a constant (field)

    static void greet(String name) {                     // a method
        System.out.println("Welcome, " + name + ", to Java at " + COLLEGE + "!");
    }

    public static void main(String[] args) {             // the entry point
        greet("Prasanna");
        System.out.println("Today is " + LocalDate.of(2025, 11, 26));
    }
}
