// Day 081 · Collectors: Grouping, Partitioning, Joining and toMap
// groupingBy with downstream collectors
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

record Employee(String name, String dept, String city, double salary, int age) { }

public class Example1 {
    public static void main(String[] args) {
        List<Employee> staff = List.of(
            new Employee("Anjali", "R&D", "Pune", 92_000, 29), new Employee("Bharat", "Sales", "Delhi", 61_000, 35),
            new Employee("Chhavi", "R&D", "Bengaluru", 1_05_000, 33), new Employee("Dev", "Ops", "Delhi", 48_000, 26),
            new Employee("Ekta", "Sales", "Pune", 70_500, 41), new Employee("Faiz", "R&D", "Pune", 88_000, 27),
            new Employee("Gauri", "Ops", "Bengaluru", 52_500, 30));

        Map<String, List<String>> namesByDept = staff.stream()
            .collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.mapping(Employee::name, Collectors.toList())));
        System.out.println("names by dept   : " + namesByDept);

        Map<String, Long> countByCity = staff.stream().collect(Collectors.groupingBy(Employee::city, TreeMap::new, Collectors.counting()));
        System.out.println("count by city   : " + countByCity);

        Map<String, Double> avgSalary = staff.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new, Collectors.averagingDouble(Employee::salary)));
        avgSalary.forEach((d, s) -> System.out.printf("avg salary %-6s: %,.2f%n", d, s));

        Map<String, String> topEarner = staff.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
            Collectors.collectingAndThen(Collectors.maxBy((a, b) -> Double.compare(a.salary(), b.salary())), o -> o.map(Employee::name).orElse("-"))));
        System.out.println("top earner      : " + topEarner);

        Map<String, Map<String, Long>> nested = staff.stream().collect(Collectors.groupingBy(Employee::dept, TreeMap::new,
            Collectors.groupingBy(Employee::city, TreeMap::new, Collectors.counting())));
        System.out.println("dept -> city    : " + nested);
    }
}
