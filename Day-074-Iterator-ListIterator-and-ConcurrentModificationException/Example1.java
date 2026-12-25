// Day 074 · Iterator, ListIterator and ConcurrentModificationException
// Safe and unsafe removal while iterating
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> readings = new ArrayList<>(List.of(230, -1, 231, 0, 229, -1, 232));
        try {
            for (Integer r : readings) if (r <= 0) readings.remove(r);       // modifying during for-each
        } catch (ConcurrentModificationException e) {
            System.out.println("ConcurrentModificationException!");
        }

        List<Integer> data = new ArrayList<>(List.of(230, -1, 231, 0, 229, -1, 232));
        Iterator<Integer> it = data.iterator();
        while (it.hasNext()) if (it.next() <= 0) it.remove();               // the right way
        System.out.println("cleaned with Iterator.remove: " + data);

        List<Integer> data2 = new ArrayList<>(List.of(230, -1, 231, 0, 229, -1, 232));
        data2.removeIf(r -> r <= 0);                                          // shortest
        System.out.println("cleaned with removeIf      : " + data2);
    }
}
