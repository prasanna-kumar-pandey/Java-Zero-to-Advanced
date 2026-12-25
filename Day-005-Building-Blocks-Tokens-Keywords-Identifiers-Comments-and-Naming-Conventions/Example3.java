// Day 005 · Building Blocks: Tokens, Keywords, Identifiers, Comments and Naming Conventions
// Counting tokens of a statement
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        String statement = "int total = price * quantity ;";
        String[] tokens = statement.trim().split("\\s+");
        System.out.println("The statement \"" + statement + "\" has " + tokens.length + " tokens:");
        for (String t : tokens) {
            String kind = t.equals("int") ? "keyword"
                        : t.matches("[A-Za-z_$][A-Za-z0-9_$]*") ? "identifier"
                        : t.equals(";") ? "separator" : "operator";
            System.out.printf("  %-9s %s%n", t, kind);
        }
    }
}
