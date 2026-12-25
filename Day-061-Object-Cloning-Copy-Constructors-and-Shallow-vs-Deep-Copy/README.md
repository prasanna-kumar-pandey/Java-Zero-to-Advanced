# Day 061 · Object Cloning, Copy Constructors and Shallow vs Deep Copy

_Object-Oriented Programming_

## Ways to copy an object
1. **Copy constructor**: `new Order(other)` — recommended, clear and type-safe.
2. **Static factory**: `Order.copyOf(other)`.
3. **`clone()`**: implement `Cloneable`, override `clone()` as public, call `super.clone()`. Many pitfalls (checked exception, shallow by default, final fields) — *Effective Java* recommends copy constructors instead.

## Shallow vs deep copy
- **Shallow**: copies field values; referenced objects (lists, arrays, other objects) are **shared**.
- **Deep**: also copies the referenced objects, so the copy is fully independent.

Arrays: `arr.clone()` is shallow — for `int[][]` the rows are shared!

## Examples

### Example 1: Shallow vs deep copy with copy constructors  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

class Order {
    final String customer;
    final List<String> items;

    Order(String customer, List<String> items) { this.customer = customer; this.items = items; }

    static Order shallowCopy(Order o) { return new Order(o.customer, o.items); }                 // shares the list
    static Order deepCopy(Order o) { return new Order(o.customer, new ArrayList<>(o.items)); }  // own list
}

public class Example1 {
    public static void main(String[] args) {
        Order original = new Order("Yash", new ArrayList<>(List.of("router", "switch")));
        Order shallow = Order.shallowCopy(original);
        Order deep = Order.deepCopy(original);

        original.items.add("patch cord");
        System.out.println("original: " + original.items);
        System.out.println("shallow : " + shallow.items + "  <- changed too (shared list)");
        System.out.println("deep    : " + deep.items + "  <- independent");
    }
}
```

### Example 2: Implementing Cloneable correctly  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;

class Matrix implements Cloneable {
    private int[][] data;

    Matrix(int[][] data) { this.data = data; }

    @Override
    public Matrix clone() {
        try {
            Matrix copy = (Matrix) super.clone();         // shallow copy of the fields
            copy.data = new int[data.length][];           // deep-copy the 2D array
            for (int i = 0; i < data.length; i++) copy.data[i] = data[i].clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);                  // cannot happen: we implement Cloneable
        }
    }

    void set(int r, int c, int v) { data[r][c] = v; }

    @Override public String toString() { return Arrays.deepToString(data); }
}

public class Example2 {
    public static void main(String[] args) {
        Matrix a = new Matrix(new int[][] {{1, 2}, {3, 4}});
        Matrix b = a.clone();
        b.set(0, 0, 99);
        System.out.println("a = " + a + ", b = " + b);

        int[][] grid = {{1, 2}, {3, 4}};
        int[][] shallow = grid.clone();                   // only the outer array is copied
        shallow[1][1] = -1;
        System.out.println("grid after changing the shallow clone: " + Arrays.deepToString(grid));
    }
}
```

### Example 3: Copying an object graph: deep copy of a team with members  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.List;

class Member {
    String name;
    int tasksDone;
    Member(String n, int t) { name = n; tasksDone = t; }
    Member(Member other) { this(other.name, other.tasksDone); }       // copy constructor
    @Override public String toString() { return name + ":" + tasksDone; }
}

class Team {
    final String title;
    final List<Member> members = new ArrayList<>();
    Team(String title) { this.title = title; }
    Team(Team other) {                                                // deep copy
        this.title = other.title + " (copy)";
        for (Member m : other.members) members.add(new Member(m));
    }
}

public class Example3 {
    public static void main(String[] args) {
        Team t = new Team("Robotics");
        t.members.add(new Member("Zoya", 4));
        t.members.add(new Member("Arnav", 2));
        Team copy = new Team(t);
        t.members.get(0).tasksDone = 10;
        t.members.add(new Member("Bhavya", 1));
        System.out.println(t.title + " " + t.members);
        System.out.println(copy.title + " " + copy.members);
    }
}
```

## Practice

1. Write a copy constructor for a `Student` that has a `List<Course>`.
2. Show that `List.copyOf` and `new ArrayList<>(list)` are shallow for lists of mutable objects.
3. Deep-copy a `char[][]` game board.
4. List three problems with `Object.clone()`.

---

[⬅ Day 060](../Day-060-SOLID-Principles/README.md) · [🏠 Home](../README.md) · [Day 062 ➡](../Day-062-OOP-Practice-Day-A-Library-Management-Model/README.md)
