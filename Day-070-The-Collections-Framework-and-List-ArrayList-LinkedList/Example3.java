// Day 070 · The Collections Framework and List (ArrayList, LinkedList)
// A to-do list with List operations
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.List;

record Task(String title, int priority, boolean done) {
    Task complete() { return new Task(title, priority, true); }
}

public class Example3 {
    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Finish micro-grid assignment", 1, false));
        tasks.add(new Task("Buy multimeter", 3, false));
        tasks.add(new Task("Revise Java collections", 2, false));
        tasks.add(new Task("Call hostel warden", 3, false));

        tasks.set(1, tasks.get(1).complete());
        tasks.sort((a, b) -> a.priority() - b.priority());
        for (int i = 0; i < tasks.size(); i++) {
            Task t = tasks.get(i);
            System.out.printf("%d. [%s] P%d %s%n", i + 1, t.done() ? "x" : " ", t.priority(), t.title());
        }
        tasks.removeIf(Task::done);
        System.out.println("pending: " + tasks.size() + ", top priority: " + tasks.get(0).title());
    }
}
