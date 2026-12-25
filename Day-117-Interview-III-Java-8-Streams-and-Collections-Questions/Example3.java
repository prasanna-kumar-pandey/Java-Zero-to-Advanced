// Day 117 · Interview III: Java 8 Streams and Collections Questions
// Employee analytics: the classic stream round
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
