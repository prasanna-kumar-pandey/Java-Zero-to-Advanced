// Day 074 · Iterator, ListIterator and ConcurrentModificationException
// ListIterator: walking both ways and editing in place
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Example2 {
    public static void main(String[] args) {
        List<String> steps = new ArrayList<>(List.of("isolate", "test", "repair", "energise"));
        ListIterator<String> it = steps.listIterator();
        while (it.hasNext()) {
            int i = it.nextIndex();
            String s = it.next();
            it.set((i + 1) + "." + s.toUpperCase());              // replace the current element
            if (s.equals("isolate")) it.add("2.EARTH (added)");    // insert after it
        }
        System.out.println(steps);
        StringBuilder back = new StringBuilder("backwards:");
        while (it.hasPrevious()) back.append(' ').append(it.previous());
        System.out.println(back);
    }
}
