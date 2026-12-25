// Day 038 · Important String Methods
// Transforming: substring, replace, trim, split, join
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String email = "  Prasanna.Pandey@Example.COM  ";
        String clean = email.strip().toLowerCase();
        String user = clean.substring(0, clean.indexOf('@'));
        String domain = clean.substring(clean.indexOf('@') + 1);
        System.out.println("clean = [" + clean + "], user = " + user + ", domain = " + domain);

        String csv = "R-phase,231.5,  Y-phase ,229.8,B-phase,  232.1";
        String[] parts = csv.split("\\s*,\\s*");
        for (int i = 0; i < parts.length; i += 2) System.out.println(parts[i].trim() + " -> " + Double.parseDouble(parts[i + 1]) + " V");

        System.out.println(String.join(" | ", "Generation", "Transmission", "Distribution"));
        System.out.println("2026-11-26".replace('-', '/') + "  " + "a1b22c333".replaceAll("[0-9]+", "#"));
        System.out.println("split with limit: " + java.util.Arrays.toString("a:b:c:d".split(":", 2)));
        System.out.println("=".repeat(20));
    }
}
