// Day 078 · Lambda Expressions
// From anonymous class to lambda
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<String> feeders = new ArrayList<>(List.of("Industrial-3", "Rural-12", "City-1", "Hospital"));

        feeders.sort(new Comparator<String>() {                 // before Java 8
            @Override public int compare(String a, String b) { return Integer.compare(a.length(), b.length()); }
        });
        System.out.println("anonymous class : " + feeders);

        feeders.sort((a, b) -> b.compareTo(a));                 // lambda
        System.out.println("lambda (desc)   : " + feeders);

        feeders.sort(Comparator.comparing(String::length));     // method reference + helper
        System.out.println("comparing(...)  : " + feeders);

        Runnable greet = () -> System.out.println("Runnable lambda says hello");
        greet.run();
        new Thread(() -> System.out.println("lambda running in thread " + Thread.currentThread().getName())).start();
    }
}
