# Day 117 · Interview III: Java 8 Streams and Collections Questions

_Interview Preparation_

## Frequently asked stream problems
1. Find duplicate elements · 2. First non-repeated character · 3. Second highest number · 4. Group employees by department and find the highest paid in each · 5. Count occurrences of each word · 6. Sort a map by values · 7. Join strings with a delimiter · 8. Partition into even and odd · 9. Flatten a list of lists · 10. Find the longest string · 11. Sum of squares of even numbers · 12. Convert a list to a map · 13. Check if all are positive · 14. Average salary by gender/city · 15. Top N elements.

Explain the choice of collector and the complexity in the interview, not just the code.

## Examples

### Example 1: Fifteen stream questions in one program  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Collections questions: choosing structures and their complexity  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Example2 {
    public static void main(String[] args) {
        System.out.println("""
                Operation complexity (average):
                  ArrayList    get O(1)   add end O(1)*   insert middle O(n)   contains O(n)
                  LinkedList   get O(n)   add ends O(1)   insert at node O(1)  contains O(n)
                  HashMap      get/put O(1)   ordering: none
                  LinkedHashMap get/put O(1)  ordering: insertion or access (LRU)
                  TreeMap      get/put O(log n)  ordering: sorted keys
                  PriorityQueue offer/poll O(log n)  peek O(1)
                  ArrayDeque   push/pop/offer/poll O(1)
                """);
        Map<String, Integer> hash = new HashMap<>(), linked = new LinkedHashMap<>(), tree = new TreeMap<>();
        for (String k : new String[] {"zeta", "alpha", "mu", "beta"}) { hash.put(k, k.length()); linked.put(k, k.length()); tree.put(k, k.length()); }
        System.out.println("LinkedHashMap keeps insertion order: " + linked.keySet());
        System.out.println("TreeMap keeps keys sorted         : " + tree.keySet());
        System.out.println("HashMap has all keys (order not guaranteed): " + hash.keySet().containsAll(tree.keySet()));

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 1; i <= 3; i++) stack.push(i);
        System.out.println("ArrayDeque as stack pops: " + stack.pop() + " " + stack.pop() + " " + stack.pop());
        Map<String, Integer> withNull = new HashMap<>();
        withNull.put(null, 1);
        System.out.println("HashMap allows one null key: " + withNull.get(null));
        try { new TreeMap<String, Integer>().put(null, 1); } catch (NullPointerException e) { System.out.println("TreeMap rejects null keys (needs compareTo)"); }
    }
}
```

### Example 3: Employee analytics: the classic stream round  ([`Example3.java`](Example3.java))

```java
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Example3 {
    record Employee(int id, String name, int age, String gender, String dept, int joinYear, double salary) { }

    public static void main(String[] args) {
        List<Employee> list = List.of(
            new Employee(1, "Arjun", 32, "M", "Engineering", 2016, 1_25_000), new Employee(2, "Bhavna", 25, "F", "HR", 2022, 48_000),
            new Employee(3, "Chetan", 28, "M", "Engineering", 2019, 92_000), new Employee(4, "Deepa", 41, "F", "Finance", 2011, 1_40_000),
            new Employee(5, "Ehsaan", 23, "M", "Engineering", 2024, 60_000), new Employee(6, "Farah", 35, "F", "Engineering", 2015, 1_32_000),
            new Employee(7, "Girish", 30, "M", "Finance", 2018, 78_000), new Employee(8, "Hema", 27, "F", "HR", 2020, 55_000));

        System.out.println("count by gender     : " + list.stream().collect(Collectors.groupingBy(Employee::gender, TreeMap::new, Collectors.counting())));
        System.out.println("departments         : " + list.stream().map(Employee::dept).distinct().sorted().toList());
        System.out.println("avg age by gender   : " + list.stream().collect(Collectors.groupingBy(Employee::gender, TreeMap::new, Collectors.averagingInt(Employee::age))));
        System.out.println("highest paid        : " + list.stream().max(Comparator.comparingDouble(Employee::salary)).map(Employee::name).orElse("-"));
        System.out.println("joined after 2018   : " + list.stream().filter(e -> e.joinYear() > 2018).map(Employee::name).toList());
        System.out.println("youngest in Eng.    : " + list.stream().filter(e -> e.dept().equals("Engineering")).min(Comparator.comparingInt(Employee::age)).map(Employee::name).orElse("-"));
        System.out.println("most experienced    : " + list.stream().min(Comparator.comparingInt(Employee::joinYear)).map(Employee::name).orElse("-"));
        Map<String, Double> total = list.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.summingDouble(Employee::salary)));
        System.out.println("salary bill by dept : " + total);
        System.out.println("age > 30 vs <= 30   : " + list.stream().collect(Collectors.partitioningBy(e -> e.age() > 30, Collectors.mapping(Employee::name, Collectors.toList()))));
        var stats = list.stream().mapToDouble(Employee::salary).summaryStatistics();
        System.out.printf("salary stats        : min %.0f, max %.0f, avg %.2f%n", stats.getMin(), stats.getMax(), stats.getAverage());
    }
}
```

## Practice

1. Find the department with the most employees.
2. Find employees whose name starts with a vowel, sorted by salary.
3. Find the nth highest salary with streams.
4. Explain why `Collectors.toMap` throws on duplicate keys and how to fix it.

---

[⬅ Day 116](../Day-116-Interview-II-Core-Java-Theory-Questions/README.md) · [🏠 Home](../README.md) · [Day 118 ➡](../Day-118-Interview-IV-Coding-Problems-with-Clean-Solutions/README.md)
