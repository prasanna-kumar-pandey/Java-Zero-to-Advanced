// Day 030 · Recursion Problems: Tower of Hanoi, Permutations and Backtracking
// Subset sum: choose loads that exactly match the generator capacity
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static final String[] names = {"Pump", "Lights", "Fan bank", "Heater", "Lift", "Computers"};
    static final int[] kw = {7, 3, 5, 9, 11, 4};

    static void choose(int index, int remaining, List<String> chosen, List<String> solutions) {
        if (remaining == 0) { solutions.add(String.join(" + ", chosen)); return; }
        if (index == kw.length || remaining < 0) return;
        chosen.add(names[index] + "(" + kw[index] + ")");          // take this load
        choose(index + 1, remaining - kw[index], chosen, solutions);
        chosen.remove(chosen.size() - 1);                         // undo (backtrack)
        choose(index + 1, remaining, chosen, solutions);           // skip this load
    }

    public static void main(String[] args) {
        int capacity = 20;
        List<String> solutions = new ArrayList<>();
        choose(0, capacity, new ArrayList<>(), solutions);
        System.out.println("combinations using exactly " + capacity + " kW:");
        solutions.forEach(s -> System.out.println("  " + s));
    }
}
