// Day 027 · Parameters: Java is Always Pass-by-Value
// Primitives vs objects as parameters
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    static void tryChange(int n) { n = 100; }
    static void changeArray(int[] arr) { arr[0] = 100; }               // changes the shared object
    static void replaceArray(int[] arr) { arr = new int[] {7, 7, 7}; } // changes only the local copy of the reference
    static void addItem(List<String> list) { list.add("added inside"); }

    public static void main(String[] args) {
        int x = 5;
        tryChange(x);
        System.out.println("x after tryChange: " + x);

        int[] a = {1, 2, 3};
        changeArray(a);
        System.out.println("a[0] after changeArray: " + a[0]);
        replaceArray(a);
        System.out.println("a after replaceArray: " + java.util.Arrays.toString(a) + " (not 7 7 7)");

        List<String> items = new ArrayList<>();
        addItem(items);
        System.out.println("items: " + items);
    }
}
