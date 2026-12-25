// Day 019 · The switch Statement and Switch Expressions
// Pattern matching for switch with guards (Java 21)
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static String describe(Object o) {
        return switch (o) {
            case null -> "null value";
            case Integer i when i < 0 -> "negative integer " + i;
            case Integer i -> "integer " + i + (i % 2 == 0 ? " (even)" : " (odd)");
            case Double d -> String.format("double %.2f", d);
            case String s when s.isBlank() -> "blank string";
            case String s -> "string \"" + s + "\" with " + s.length() + " chars";
            case int[] arr -> "int array of length " + arr.length;
            default -> "some " + o.getClass().getSimpleName();
        };
    }

    public static void main(String[] args) {
        Object[] things = {42, -7, 3.14159, "Kurukshetra", "  ", new int[] {1, 2, 3}, 'Z', null};
        for (Object t : things) System.out.println(describe(t));
    }
}
