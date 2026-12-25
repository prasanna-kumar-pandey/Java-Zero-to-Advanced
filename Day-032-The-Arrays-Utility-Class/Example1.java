// Day 032 · The Arrays Utility Class
// Sorting, searching and filling
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;

public class Example1 {
    public static void main(String[] args) {
        int[] a = {42, 7, 19, 88, 3, 56, 19};
        Arrays.sort(a);
        System.out.println("sorted       : " + Arrays.toString(a));
        System.out.println("search 56    : index " + Arrays.binarySearch(a, 56));
        int r = Arrays.binarySearch(a, 50);
        System.out.println("search 50    : " + r + " -> would be inserted at " + (-r - 1));

        String[] cities = {"Panipat", "Ambala", "Karnal", "Kurukshetra"};
        Arrays.sort(cities);
        System.out.println("cities       : " + Arrays.toString(cities));
        Arrays.sort(cities, (x, y) -> y.length() - x.length());
        System.out.println("by length    : " + Arrays.toString(cities));

        double[] slots = new double[6];
        Arrays.fill(slots, 1.5);
        Arrays.fill(slots, 2, 4, 9.9);
        System.out.println("fill         : " + Arrays.toString(slots));

        int[] squares = new int[8];
        Arrays.setAll(squares, i -> i * i);
        System.out.println("setAll       : " + Arrays.toString(squares));
    }
}
