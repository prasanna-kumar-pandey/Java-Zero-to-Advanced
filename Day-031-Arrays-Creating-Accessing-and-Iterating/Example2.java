// Day 031 · Arrays: Creating, Accessing and Iterating
// References vs copies
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;

public class Example2 {
    public static void main(String[] args) {
        int[] original = {10, 20, 30};
        int[] sameArray = original;              // NOT a copy: two names, one array
        int[] copy = original.clone();           // a real copy
        int[] bigger = Arrays.copyOf(original, 5);
        int[] part = Arrays.copyOfRange(original, 1, 3);

        sameArray[0] = 999;
        System.out.println("original : " + Arrays.toString(original) + " (changed through sameArray!)");
        System.out.println("copy     : " + Arrays.toString(copy));
        System.out.println("bigger   : " + Arrays.toString(bigger));
        System.out.println("part     : " + Arrays.toString(part));
        System.out.println("original == copy? " + (original == copy) + ", Arrays.equals? " + Arrays.equals(copy, new int[] {10, 20, 30}));
    }
}
