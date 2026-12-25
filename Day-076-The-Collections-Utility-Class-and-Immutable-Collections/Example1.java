// Day 076 · The Collections Utility Class and Immutable Collections
// Collections utility methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(5, 3, 9, 1, 7, 3, 3));
        System.out.println("max " + Collections.max(nums) + ", min " + Collections.min(nums) + ", frequency(3) " + Collections.frequency(nums, 3));
        Collections.sort(nums);
        System.out.println("sorted " + nums + ", binarySearch(7) " + Collections.binarySearch(nums, 7));
        Collections.reverse(nums);
        System.out.println("reversed " + nums);
        Collections.rotate(nums, 2);
        System.out.println("rotated by 2 " + nums);
        Collections.swap(nums, 0, 2);
        System.out.println("swap(0, 2) " + nums);
        Collections.shuffle(nums, new Random(42));
        System.out.println("shuffled (seed 42) " + nums);
        System.out.println("nCopies " + Collections.nCopies(4, "--") + ", disjoint " + Collections.disjoint(List.of(1, 2), List.of(3, 4)));
    }
}
