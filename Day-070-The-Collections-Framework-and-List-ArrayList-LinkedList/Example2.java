// Day 070 · The Collections Framework and List (ArrayList, LinkedList)
// ArrayList vs LinkedList performance
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Example2 {
    static long timeMs(Runnable r) {
        long t = System.nanoTime();
        r.run();
        return (System.nanoTime() - t) / 1_000_000;
    }

    public static void main(String[] args) {
        int n = 30_000;
        List<Integer> array = new ArrayList<>(), linked = new LinkedList<>();
        for (int i = 0; i < n; i++) { array.add(i); linked.add(i); }

        long arrGet = timeMs(() -> { long s = 0; for (int i = 0; i < n; i++) s += array.get(i); });
        long linGet = timeMs(() -> { long s = 0; for (int i = 0; i < n; i += 10) s += linked.get(i); });   // only 1/10 of the gets!
        System.out.println("random get: ArrayList " + arrGet + " ms, LinkedList (10% of the gets) " + linGet + " ms");

        LinkedList<Integer> ll = new LinkedList<>(linked);
        long linFront = timeMs(() -> { for (int i = 0; i < n; i++) ll.addFirst(i); });
        List<Integer> al = new ArrayList<>(array);
        long arrFront = timeMs(() -> { for (int i = 0; i < n; i++) al.add(0, i); });
        System.out.println("add at front: LinkedList " + linFront + " ms, ArrayList " + arrFront + " ms");
        System.out.println("sizes " + ll.size() + " " + al.size());
    }
}
