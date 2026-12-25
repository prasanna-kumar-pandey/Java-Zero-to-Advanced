// Day 043 · Text Blocks, Formatting and Useful String Utilities
// StringJoiner, encodings and null-safe defaults
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.StringJoiner;

public class Example3 {
    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner(", ", "{", "}");
        sj.setEmptyValue("EMPTY");
        System.out.println("empty joiner: " + sj);
        for (String s : new String[] {"solar", "wind", "hydro"}) sj.add(s);
        System.out.println("joiner: " + sj);

        String text = "नमस्ते Java";
        byte[] utf8 = text.getBytes(StandardCharsets.UTF_8);
        System.out.println(text.length() + " chars -> " + utf8.length + " bytes in UTF-8");
        System.out.println("decoded back: " + new String(utf8, StandardCharsets.UTF_8));

        String nickname = null;
        System.out.println("hello, " + Objects.requireNonNullElse(nickname, "guest"));
        System.out.println("toString of null: " + Objects.toString(nickname, "n/a"));
    }
}
