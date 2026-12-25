# Day 075 · Comparable and Comparator

_Generics and Collections_

## Natural order: Comparable
```java
class Student implements Comparable<Student> {
    public int compareTo(Student o) { return Integer.compare(roll, o.roll); }
}
Collections.sort(list);   list.sort(null);   new TreeSet<>(list)
```
`compareTo` returns negative / 0 / positive. Keep it consistent with `equals`.

## Other orders: Comparator
```java
Comparator<Student> byCgpa = Comparator.comparingDouble(Student::cgpa);
list.sort(byCgpa.reversed());
list.sort(Comparator.comparing(Student::branch)
                    .thenComparing(Student::cgpa, Comparator.reverseOrder())
                    .thenComparing(Student::name));
Comparator.nullsFirst(...), Comparator.naturalOrder(), Comparator.reverseOrder()
```
Avoid `a - b` comparators for large ints (overflow) — use `Integer.compare`.

## Examples

### Example 1: Natural ordering with Comparable  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

class Version implements Comparable<Version> {
    final int major, minor, patch;
    Version(String s) {
        String[] p = s.split("\\.");
        major = Integer.parseInt(p[0]); minor = Integer.parseInt(p[1]); patch = Integer.parseInt(p[2]);
    }
    @Override public int compareTo(Version o) {
        if (major != o.major) return Integer.compare(major, o.major);
        if (minor != o.minor) return Integer.compare(minor, o.minor);
        return Integer.compare(patch, o.patch);
    }
    @Override public boolean equals(Object o) { return o instanceof Version v && compareTo(v) == 0; }
    @Override public int hashCode() { return (major * 1000 + minor) * 1000 + patch; }
    @Override public String toString() { return major + "." + minor + "." + patch; }
}

public class Example1 {
    public static void main(String[] args) {
        List<Version> versions = new ArrayList<>();
        for (String s : new String[] {"1.10.0", "1.2.9", "2.0.0", "1.2.10", "0.9.5"}) versions.add(new Version(s));
        Collections.sort(versions);
        System.out.println("sorted: " + versions + "  (string sort would put 1.10.0 before 1.2.9)");
        System.out.println("latest: " + Collections.max(versions) + ", TreeSet: " + new TreeSet<>(versions));
    }
}
```

### Example 2: Comparator chains: sorting students many ways  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

record Student(String name, String branch, double cgpa, int year) { }

public class Example2 {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>(List.of(
            new Student("Pooja", "EE", 8.9, 3), new Student("Qasim", "CS", 9.2, 2),
            new Student("Riya", "EE", 9.4, 4), new Student("Sahil", "ME", 7.8, 3),
            new Student("Tanvi", "CS", 9.2, 4), new Student("Ujjwal", "EE", 8.9, 2)));

        list.sort(Comparator.comparing(Student::name));
        System.out.println("by name: " + list.stream().map(Student::name).toList());

        list.sort(Comparator.comparingDouble(Student::cgpa).reversed().thenComparing(Student::name));
        System.out.println("by cgpa desc, then name:");
        list.forEach(s -> System.out.println("  " + s));

        list.sort(Comparator.comparing(Student::branch).thenComparing(Student::year, Comparator.reverseOrder()));
        System.out.println("by branch, senior first: " + list.stream().map(s -> s.branch() + "-" + s.year() + "-" + s.name()).toList());
    }
}
```

### Example 3: nullsFirst, reverseOrder and the subtraction overflow bug  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Veer", null, "anil", "Bela", null, "chetan"));
        names.sort(Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER));
        System.out.println("nullsFirst, case-insensitive: " + names);
        names.sort(Comparator.nullsLast(Comparator.<String>naturalOrder().reversed()));
        System.out.println("nullsLast, reverse natural  : " + names);

        Integer[] values = {Integer.MAX_VALUE, -10, Integer.MIN_VALUE, 5};
        Integer[] wrong = values.clone(), right = values.clone();
        Arrays.sort(wrong, (a, b) -> a - b);                     // overflows!
        Arrays.sort(right, Integer::compare);
        System.out.println("with a - b      : " + Arrays.toString(wrong));
        System.out.println("Integer.compare : " + Arrays.toString(right));
    }
}
```

## Practice

1. Make `Employee` comparable by id and sort by salary descending with a Comparator.
2. Sort strings by length, then alphabetically.
3. Sort files by extension, then by size.
4. Why should `compareTo` be consistent with `equals` for TreeSet?

---

[⬅ Day 074](../Day-074-Iterator-ListIterator-and-ConcurrentModificationException/README.md) · [🏠 Home](../README.md) · [Day 076 ➡](../Day-076-The-Collections-Utility-Class-and-Immutable-Collections/README.md)
