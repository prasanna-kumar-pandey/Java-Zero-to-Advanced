// Day 073 · Queue, Deque, Stack and PriorityQueue
// PriorityQueue: emergency room triage and top-K
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Comparator;
import java.util.PriorityQueue;

record Patient(String name, int severity, int arrival) { }

public class Example3 {
    public static void main(String[] args) {
        PriorityQueue<Patient> er = new PriorityQueue<>(
            Comparator.comparingInt(Patient::severity).reversed().thenComparingInt(Patient::arrival));
        er.offer(new Patient("Kabir", 3, 1));
        er.offer(new Patient("Leela", 9, 2));
        er.offer(new Patient("Manav", 5, 3));
        er.offer(new Patient("Nidhi", 9, 4));
        er.offer(new Patient("Ojas", 1, 5));
        while (!er.isEmpty()) {
            Patient p = er.poll();
            System.out.println("treat " + p.name() + " (severity " + p.severity() + ", arrived #" + p.arrival() + ")");
        }

        int[] loadsKw = {42, 87, 15, 66, 93, 28, 71, 55};
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();      // keep the 3 largest
        for (int x : loadsKw) {
            minHeap.offer(x);
            if (minHeap.size() > 3) minHeap.poll();
        }
        System.out.println("top 3 loads (heap order, not sorted): " + minHeap);
    }
}
