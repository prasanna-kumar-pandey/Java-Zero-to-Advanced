// Day 117 · Interview III: Java 8 Streams and Collections Questions
// Fifteen stream questions in one program
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Example1 {
    record Emp(String name, String dept, String city, double salary) { }

    public static void main(String[] args) {
        List<Integer> nums = List.of(5, 3, 9, 3, 7, 9, 1, 8, 9, 2);
        List<String> words = List.of("java", "stream", "lambda", "java", "map", "filter", "stream", "java");
        List<Emp> emps = List.of(new Emp("Asha", "R&D", "Pune", 95_000), new Emp("Bilal", "Sales", "Delhi", 60_000),
            new Emp("Chirag", "R&D", "Delhi", 110_000), new Emp("Divya", "Sales", "Pune", 72_000), new Emp("Eshan", "Ops", "Pune", 50_000));

        Set<Integer> seen = new HashSet<>();
        System.out.println(" 1 duplicates          : " + nums.stream().filter(n -> !seen.add(n)).collect(Collectors.toSet()));
        String text = "swiss";
        System.out.println(" 2 first non-repeated  : " + text.chars().mapToObj(c -> (char) c)
            .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
            .entrySet().stream().filter(e -> e.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null));
        System.out.println(" 3 second highest      : " + nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow());
        System.out.println(" 4 top paid per dept   : " + emps.stream().collect(Collectors.groupingBy(Emp::dept,
            Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Emp::salary)), o -> o.orElseThrow().name()))));
        System.out.println(" 5 word counts         : " + words.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting())));
        Map<String, Long> wc = words.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting()));
        System.out.println(" 6 map sorted by value : " + wc.entrySet().stream().sorted(Map.Entry.<String, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
            .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x, y) -> x, LinkedHashMap::new)));
        System.out.println(" 7 joined              : " + words.stream().distinct().collect(Collectors.joining(" | ", "<", ">")));
        System.out.println(" 8 even/odd            : " + nums.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0)));
        System.out.println(" 9 flatten             : " + List.of(List.of(1, 2), List.of(3), List.of(4, 5)).stream().flatMap(List::stream).toList());
        System.out.println("10 longest word        : " + words.stream().max(Comparator.comparingInt(String::length)).orElse(""));
        System.out.println("11 sum squares of even : " + nums.stream().filter(n -> n % 2 == 0).mapToInt(n -> n * n).sum());
        System.out.println("12 list to map         : " + emps.stream().collect(Collectors.toMap(Emp::name, Emp::city)).entrySet().stream().sorted(Map.Entry.comparingByKey()).toList());
        System.out.println("13 all positive?       : " + nums.stream().allMatch(n -> n > 0));
        System.out.println("14 avg salary by city  : " + emps.stream().collect(Collectors.groupingBy(Emp::city, Collectors.averagingDouble(Emp::salary))));
        System.out.println("15 top 3 distinct      : " + nums.stream().distinct().sorted(Comparator.reverseOrder()).limit(3).toList());
        System.out.println("bonus: frequency of chars: " + Arrays.stream("banana".split("")).collect(Collectors.groupingBy(c -> c, Collectors.counting())));
    }
}
