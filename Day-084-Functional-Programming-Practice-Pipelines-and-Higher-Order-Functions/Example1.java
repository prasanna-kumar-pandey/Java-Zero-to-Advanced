// Day 084 · Functional Programming Practice: Pipelines and Higher-Order Functions
// A text analysis pipeline
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example1 {
    public static void main(String[] args) {
        String text = """
            Java is a high level, class based, object oriented programming language.
            Java applications are compiled to bytecode that can run on any Java virtual machine.
            The language syntax is similar to C and C++, but Java has fewer low level facilities.
            """;
        var words = Arrays.stream(text.toLowerCase().split("[^a-z+]+")).filter(w -> !w.isBlank()).toList();
        System.out.println("words: " + words.size() + ", distinct: " + words.stream().distinct().count());

        Map<String, Long> freq = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("top 4: " + freq.entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .limit(4).map(e -> e.getKey() + "=" + e.getValue()).toList());
        System.out.println("longest: " + words.stream().max(Comparator.comparingInt(String::length)).orElse(""));
        System.out.println("by length: " + words.stream().distinct().collect(Collectors.groupingBy(String::length, Collectors.counting())));
        System.out.printf("average word length %.2f%n", words.stream().mapToInt(String::length).average().orElse(0));
    }
}
