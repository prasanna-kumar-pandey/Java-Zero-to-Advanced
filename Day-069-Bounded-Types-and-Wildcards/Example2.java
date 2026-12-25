// Day 069 · Bounded Types and Wildcards
// Lower bounds and PECS: a consumer list
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static void addSquares(List<? super Integer> out, int n) {     // can write Integers
        for (int i = 1; i <= n; i++) out.add(i * i);
    }

    static <T> void copy(List<? super T> dest, List<? extends T> src) {   // PECS
        for (T item : src) dest.add(item);
    }

    static void printAll(List<?> list) {                              // unbounded: only read as Object
        StringBuilder sb = new StringBuilder();
        for (Object o : list) sb.append(o).append(' ');
        System.out.println(sb.toString().trim() + "  (size " + list.size() + ")");
    }

    public static void main(String[] args) {
        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        addSquares(numbers, 5);
        addSquares(objects, 3);
        printAll(numbers);
        printAll(objects);

        List<Object> all = new ArrayList<>(List.of("start"));
        copy(all, List.of(1.5, 2.5));
        copy(all, List.of("x", "y"));
        printAll(all);
    }
}
