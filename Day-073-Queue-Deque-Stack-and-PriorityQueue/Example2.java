// Day 073 · Queue, Deque, Stack and PriorityQueue
// Balanced brackets and postfix evaluation with a stack
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayDeque;
import java.util.Deque;

public class Example2 {
    static boolean balanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if ("([{".indexOf(c) >= 0) stack.push(c);
            else if (")]}".indexOf(c) >= 0) {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ("([{".indexOf(open) != ")]}".indexOf(c)) return false;
            }
        }
        return stack.isEmpty();
    }

    static double postfix(String expr) {
        Deque<Double> st = new ArrayDeque<>();
        for (String tok : expr.split(" ")) {
            switch (tok) {
                case "+" -> st.push(st.pop() + st.pop());
                case "*" -> st.push(st.pop() * st.pop());
                case "-" -> { double b = st.pop(), a = st.pop(); st.push(a - b); }
                case "/" -> { double b = st.pop(), a = st.pop(); st.push(a / b); }
                default -> st.push(Double.parseDouble(tok));
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        for (String s : new String[] {"{[()()]}", "([)]", "((", "a*(b+c)-[d/e]"}) System.out.println(s + " balanced? " + balanced(s));
        System.out.println("postfix '5 1 2 + 4 * + 3 -' = " + postfix("5 1 2 + 4 * + 3 -"));
        System.out.println("postfix '230 10 * 0.9 *'  = " + postfix("230 10 * 0.9 *"));
    }
}
