// Day 073 · Queue, Deque, Stack and PriorityQueue
// Queue for a ticket counter and Deque as a stack
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class Example1 {
    public static void main(String[] args) {
        Queue<String> counter = new ArrayDeque<>();
        for (String p : new String[] {"Gita", "Harsh", "Ira", "Jai"}) counter.offer(p);
        System.out.println("queue " + counter + ", next is " + counter.peek());
        while (!counter.isEmpty()) System.out.println("  serving " + counter.poll() + ", waiting " + counter.size());
        System.out.println("poll on empty queue: " + counter.poll());

        Deque<String> history = new ArrayDeque<>();                 // browser back button
        for (String page : new String[] {"home", "courses", "java", "collections"}) history.push(page);
        System.out.println("history (top first) " + history);
        System.out.println("back from " + history.pop() + " to " + history.peek());

        Deque<Integer> d = new ArrayDeque<>();
        d.offerFirst(2); d.offerFirst(1); d.offerLast(3); d.offerLast(4);
        System.out.println("deque " + d + ", pollLast " + d.pollLast() + ", pollFirst " + d.pollFirst() + " -> " + d);
    }
}
