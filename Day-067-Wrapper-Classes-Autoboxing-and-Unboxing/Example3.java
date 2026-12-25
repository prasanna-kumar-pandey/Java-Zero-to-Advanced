// Day 067 · Wrapper Classes, Autoboxing and Unboxing
// NullPointerException from unboxing and the remove(int) trap
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Example3 {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("MCB", 40);
        try {
            int fuses = stock.get("fuse");                 // get returns null -> unboxing fails
            System.out.println(fuses);
        } catch (NullPointerException e) {
            System.out.println("NPE while unboxing a missing value");
        }
        int fuses = stock.getOrDefault("fuse", 0);         // safe
        System.out.println("fuses = " + fuses);

        List<Integer> nums = new ArrayList<>(List.of(5, 1, 7, 1, 9));
        nums.remove(1);                                    // removes INDEX 1
        System.out.println("after remove(1): " + nums);
        nums.remove(Integer.valueOf(1));                   // removes VALUE 1
        System.out.println("after remove(Integer.valueOf(1)): " + nums);

        long t0 = System.nanoTime();
        Long boxed = 0L;
        for (int i = 0; i < 2_000_000; i++) boxed += i;    // creates millions of Long objects
        long t1 = System.nanoTime();
        long prim = 0;
        for (int i = 0; i < 2_000_000; i++) prim += i;
        long t2 = System.nanoTime();
        System.out.println("same sum: " + (boxed == prim) + ", primitive loop faster: " + ((t2 - t1) < (t1 - t0)));
    }
}
