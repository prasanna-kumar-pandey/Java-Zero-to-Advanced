// Day 067 · Wrapper Classes, Autoboxing and Unboxing
// Boxing, unboxing and useful wrapper methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>();
        marks.add(78);                         // autoboxing int -> Integer
        marks.add(91);
        marks.add(64);
        int total = 0;
        for (int m : marks) total += m;        // unboxing Integer -> int
        System.out.println("marks " + marks + " total " + total);

        System.out.println("Integer.parseInt(\"2026\") + 1 = " + (Integer.parseInt("2026") + 1));
        System.out.println("Double.valueOf(\"3.5\") * 2 = " + Double.valueOf("3.5") * 2);
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE + ", Long.MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("Integer.compare(3, 7) = " + Integer.compare(3, 7) + ", Integer.max(3, 7) = " + Integer.max(3, 7));
        System.out.println("Integer.toHexString(255) = " + Integer.toHexString(255) + ", bitCount(255) = " + Integer.bitCount(255));
        System.out.println("Boolean.parseBoolean(\"TRUE\") = " + Boolean.parseBoolean("TRUE") + ", Character.isDigit('7') = " + Character.isDigit('7'));
        System.out.println("Double.isNaN(0.0 / 0) = " + Double.isNaN(0.0 / 0) + ", Double.compare(0.1 + 0.2, 0.3) = " + Double.compare(0.1 + 0.2, 0.3));
    }
}
