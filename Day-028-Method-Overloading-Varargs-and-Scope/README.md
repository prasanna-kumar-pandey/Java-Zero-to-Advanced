# Day 028 · Method Overloading, Varargs and Scope

_Methods_

## Overloading
Several methods with the **same name** but **different parameter lists** (number, types or order of types):
```java
static int area(int side)               // square
static int area(int length, int width)  // rectangle
static double area(double radius)       // circle
```
- The return type alone is **not** enough to overload.
- The compiler chooses the most specific match at compile time: exact match → widening (int→long→double) → boxing (int→Integer) → varargs.
- `println` is the most famous overloaded method (`println(int)`, `println(String)`, `println(char[])`, …).

## Varargs (variable arguments)
```java
static int sum(int... numbers) { ... }   // numbers is an int[]
sum(); sum(5); sum(1, 2, 3); sum(new int[] {4, 5});
```
- Only one varargs parameter, and it must be the **last** one: `format(String fmt, Object... args)`.

## Scope
Local variables live in their block; parameters live in the method; fields live in the object/class. A local variable with the same name as a field **shadows** it (use `this.name` to reach the field).

## Examples

### Example 1: Overloaded area methods and overload resolution  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static double area(double radius)            { return Math.PI * radius * radius; }
    static int area(int side)                     { return side * side; }
    static int area(int length, int width)        { return length * width; }
    static double area(double a, double b, double c) {      // triangle, Heron's formula
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    static void show(long x)    { System.out.println("long version: " + x); }
    static void show(Integer x) { System.out.println("Integer version: " + x); }
    static void show(int... x)  { System.out.println("varargs version, " + x.length + " values"); }

    public static void main(String[] args) {
        System.out.println("square 4      = " + area(4));
        System.out.println("rectangle 4x6 = " + area(4, 6));
        System.out.printf("circle r=2.0  = %.3f%n", area(2.0));
        System.out.printf("triangle 3-4-5 = %.1f%n", area(3.0, 4.0, 5.0));

        show(5);          // int -> long (widening) wins over boxing and varargs
        show(5, 6);       // only varargs fits
    }
}
```

### Example 2: Varargs methods  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static int sum(int... values) {
        int s = 0;
        for (int v : values) s += v;
        return s;
    }

    static double average(String label, double... values) {
        if (values.length == 0) return 0;
        double s = 0;
        for (double v : values) s += v;
        System.out.printf("%s: %d values%n", label, values.length);
        return s / values.length;
    }

    static String joinWith(String sep, Object... parts) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) sb.append(i == 0 ? "" : sep).append(parts[i]);
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(sum() + " " + sum(5) + " " + sum(1, 2, 3, 4) + " " + sum(new int[] {10, 20}));
        System.out.printf("%.2f%n", average("voltages", 229.5, 231.0, 230.4));
        System.out.println(joinWith(" -> ", "Generation", "Transmission", "Distribution", 3, 'X'));
    }
}
```

### Example 3: Shadowing: local variables, parameters and fields  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static int count = 100;                 // a field
    private final String name;

    Example3(String name) {
        this.name = name;                   // the parameter shadows the field: this.name reaches the field
    }

    static void demo() {
        int count = 5;                      // local variable shadows the static field
        System.out.println("local count = " + count + ", field count = " + Example3.count);
    }

    public static void main(String[] args) {
        demo();
        Example3 m = new Example3("meter-7");
        System.out.println("name field = " + m.name);
        for (int i = 0; i < 2; i++) {
            int square = i * i;
            System.out.println("i = " + i + ", square = " + square);
        }
    }
}
```

## Practice

1. Overload `max` for two ints, three ints and an int array.
2. Write `static String format(String pattern, Object... values)` that replaces each `{}` with the next value.
3. Which `print` method is called for `print(5L)` if only `print(int)` and `print(double)` exist?
4. Why is `void f(int... a, String s)` not allowed?

---

[⬅ Day 027](../Day-027-Parameters-Java-is-Always-Pass-by-Value/README.md) · [🏠 Home](../README.md) · [Day 029 ➡](../Day-029-Recursion/README.md)
