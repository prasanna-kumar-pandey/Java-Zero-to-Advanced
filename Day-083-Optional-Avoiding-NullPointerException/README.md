# Day 083 · Optional: Avoiding NullPointerException

_Functional Programming_

## A box that may be empty
```java
Optional<String> maybe = Optional.of("x");        // value must not be null
Optional<String> empty = Optional.empty();
Optional<String> fromNullable = Optional.ofNullable(map.get(k));
```
Use `Optional` as a **return type** to say "there may be no result" (`findFirst`, `max`, a repository lookup).

## Using it
| Method | Does |
|--------|------|
| `isPresent()`, `isEmpty()` (11) | test |
| `get()` / `orElseThrow()` | value or `NoSuchElementException` (prefer `orElseThrow`) |
| `orElse(default)` | value or default (default is always evaluated) |
| `orElseGet(supplier)` | lazy default |
| `orElseThrow(() -> new X())` | custom exception |
| `ifPresent(consumer)`, `ifPresentOrElse(c, r)` (9) | act |
| `map`, `flatMap`, `filter` | transform safely |
| `or(supplier)` (9), `stream()` (9) | alternatives |

## Don'ts
Don't use Optional for fields, method parameters or collections (return an empty list instead). Don't call `get()` without checking. Primitive versions: `OptionalInt`, `OptionalDouble`.

## Examples

### Example 1: Returning Optional from a lookup  ([`Example1.java`](Example1.java))

```java
import java.util.List;
import java.util.Optional;

record User(String id, String name, String email) { }

public class Example1 {
    static final List<User> users = List.of(new User("u1", "Harleen", "harleen@example.com"), new User("u2", "Ishaan", null));

    static Optional<User> findById(String id) {
        return users.stream().filter(u -> u.id().equals(id)).findFirst();
    }

    public static void main(String[] args) {
        System.out.println("u1 present? " + findById("u1").isPresent() + ", u9 empty? " + findById("u9").isEmpty());
        System.out.println("name of u1: " + findById("u1").map(User::name).orElse("unknown"));
        System.out.println("name of u9: " + findById("u9").map(User::name).orElse("unknown"));
        findById("u1").ifPresent(u -> System.out.println("hello " + u.name()));
        findById("u9").ifPresentOrElse(u -> System.out.println("hello " + u.name()), () -> System.out.println("no such user u9"));

        String email = findById("u2").map(User::email).orElse("no email on file");     // map turns null into empty
        System.out.println("u2 email: " + email);
        try {
            findById("u9").orElseThrow(() -> new IllegalArgumentException("user u9 not found"));
        } catch (IllegalArgumentException e) {
            System.out.println("orElseThrow: " + e.getMessage());
        }
    }
}
```

### Example 2: Chaining with map, flatMap, filter and or  ([`Example2.java`](Example2.java))

```java
import java.util.Map;
import java.util.Optional;

public class Example2 {
    record Address(String city, String pincode) { }
    record Customer(String name, Optional<Address> address) { }

    static final Map<String, Customer> db = Map.of(
        "c1", new Customer("Jasleen", Optional.of(new Address("Kurukshetra", "136119"))),
        "c2", new Customer("Kunal", Optional.empty()));

    static Optional<Customer> find(String id) { return Optional.ofNullable(db.get(id)); }

    static String pincodeOf(String id) {
        return find(id)
            .flatMap(Customer::address)              // Optional<Optional<Address>> avoided
            .map(Address::pincode)
            .filter(p -> p.matches("\\d{6}"))
            .or(() -> Optional.of("pincode unknown"))
            .get();
    }

    public static void main(String[] args) {
        for (String id : new String[] {"c1", "c2", "c3"}) System.out.println(id + " -> " + pincodeOf(id));
    }
}
```

### Example 3: orElse vs orElseGet, and OptionalDouble  ([`Example3.java`](Example3.java))

```java
import java.util.Optional;
import java.util.stream.DoubleStream;

public class Example3 {
    static String expensiveDefault() {
        System.out.println("   (expensive default computed)");
        return "default";
    }

    public static void main(String[] args) {
        Optional<String> present = Optional.of("cached value");
        System.out.println("orElse    : " + present.orElse(expensiveDefault()));         // default computed anyway!
        System.out.println("orElseGet : " + present.orElseGet(Example3::expensiveDefault));  // not computed

        double avgEmpty = DoubleStream.empty().average().orElse(Double.NaN);
        System.out.println("average of nothing = " + avgEmpty + ", of 2,4,9 = " + DoubleStream.of(2, 4, 9).average().getAsDouble());
        System.out.println("Optional.stream count: " + Optional.of(5).stream().count() + " / " + Optional.empty().stream().count());
    }
}
```

## Practice

1. Write `Optional<Integer> parse(String s)` that returns empty for invalid numbers.
2. Find the cheapest product in a list and print its name or "no products".
3. Rewrite nested null checks `a != null && a.b() != null && ...` with Optional.map.
4. Why shouldn't Optional be used as a field type?

---

[⬅ Day 082](../Day-082-Primitive-Streams-and-Parallel-Streams/README.md) · [🏠 Home](../README.md) · [Day 084 ➡](../Day-084-Functional-Programming-Practice-Pipelines-and-Higher-Order-Functions/README.md)
