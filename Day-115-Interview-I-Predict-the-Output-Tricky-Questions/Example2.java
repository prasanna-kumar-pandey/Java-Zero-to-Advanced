// Day 115 · Interview I: Predict the Output (Tricky Questions)
// Objects, wrappers, static and finally traps
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static class Parent { String name = "parent"; static String kind() { return "Parent.kind"; } String who() { return "Parent.who"; } }
    static class Child extends Parent { String name = "child"; static String kind() { return "Child.kind"; } @Override String who() { return "Child.who"; } }

    @SuppressWarnings("finally")
    static int tricky() {
        try { return 1; } finally { return 2; }            // finally overrides the return
    }

    static void q(int n, String question, Object answer, String why) {
        System.out.printf("Q%d. %-40s -> %-14s %s%n", n, question, answer, why);
    }

    public static void main(String[] args) {
        Integer a = 127, b = 127, c = 1000, d = 1000;
        q(1, "Integer 127 == 127", a == b, "cached");
        q(2, "Integer 1000 == 1000", c == d, "different objects");
        String s1 = "hi", s2 = "h" + "i", s3 = new String("hi");
        q(3, "\"hi\" == \"h\" + \"i\"", s1 == s2, "constant folded at compile time");
        q(4, "\"hi\" == new String(\"hi\")", s1 == s3, "new object");
        Parent p = new Child();
        q(5, "Parent p = new Child(); p.name", p.name, "fields are not polymorphic");
        q(6, "p.who()", p.who(), "methods are (dynamic dispatch)");
        q(7, "Parent.kind() vs Child.kind()", Parent.kind() + "/" + Child.kind(), "static methods are hidden");
        q(8, "try { return 1 } finally { return 2 }", tricky(), "finally wins");
        List<Integer> list = new ArrayList<>(List.of(10, 20, 30));
        list.remove(1);
        q(9, "list[10,20,30].remove(1)", list, "removes the INDEX 1");
        char[] chars = {'a', 'b'};
        q(10, "String.valueOf(char[]) vs Object", String.valueOf(chars) + " / " + (chars.toString().startsWith("[C@") ? "[C@..." : "?"), "toString of arrays");
        StringBuilder sb1 = new StringBuilder("x"), sb2 = new StringBuilder("x");
        q(11, "sb1.equals(sb2)", sb1.equals(sb2), "StringBuilder has no equals override");
        q(12, "null instanceof Object", null instanceof Object, "instanceof is false for null");
    }
}
