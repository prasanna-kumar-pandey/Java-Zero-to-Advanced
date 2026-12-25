// Day 021 · Loops: for and the Enhanced for-each
// for-each over arrays and lists, and its limitations
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        int[] marks = {72, 88, 95, 61, 79};
        int total = 0;
        for (int m : marks) total += m;
        System.out.println("total = " + total + ", average = " + total / (double) marks.length);

        for (int m : marks) m = 100;                     // changes only the copy in m
        System.out.println("after the 'for-each assignment' marks[0] is still " + marks[0]);

        List<String> cities = new ArrayList<>(List.of("Delhi", "Ambala", "Kurukshetra", "Agra"));
        for (String c : cities) System.out.print(c + " ");
        System.out.println();

        Iterator<String> it = cities.iterator();          // removing while iterating needs an Iterator
        while (it.hasNext())
            if (it.next().startsWith("A")) it.remove();
        System.out.println("without A-cities: " + cities);
    }
}
