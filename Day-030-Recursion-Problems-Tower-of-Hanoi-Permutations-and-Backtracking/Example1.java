// Day 030 · Recursion Problems: Tower of Hanoi, Permutations and Backtracking
// Tower of Hanoi and string permutations
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    static int moves = 0;

    static void hanoi(int n, char from, char to, char via) {
        if (n == 0) return;
        hanoi(n - 1, from, via, to);
        moves++;
        if (moves <= 7) System.out.println("move " + moves + ": disk " + n + " " + from + " -> " + to);
        hanoi(n - 1, via, to, from);
    }

    static void permute(String prefix, String rest, List<String> out) {
        if (rest.isEmpty()) { out.add(prefix); return; }
        for (int i = 0; i < rest.length(); i++)
            permute(prefix + rest.charAt(i), rest.substring(0, i) + rest.substring(i + 1), out);
    }

    public static void main(String[] args) {
        hanoi(4, 'A', 'C', 'B');                          // only the first 7 moves are printed
        System.out.println("total moves for 4 disks: " + moves + " (2^4 - 1)");

        List<String> perms = new ArrayList<>();
        permute("", "RYB", perms);
        System.out.println("phase sequences: " + perms);
    }
}
