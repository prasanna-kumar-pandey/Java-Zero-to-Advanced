# Day 055 · Nested, Inner, Local and Anonymous Classes

_Object-Oriented Programming_

## Four kinds of classes inside classes
| Kind | Declared | Has access to outer instance? | Typical use |
|------|----------|-------------------------------|-------------|
| **static nested** | `static class Node` inside a class | no | helpers grouped with the outer class (`Map.Entry`, builders) |
| **inner** (non-static) | `class Iter` inside a class | yes (`Outer.this`) | iterators, objects tied to one outer object |
| **local** | inside a method | yes + effectively final locals | one-off helpers |
| **anonymous** | `new Interface() { ... }` expression | yes | quick implementations (now often lambdas) |

```java
Outer.Nested n = new Outer.Nested();
Outer outer = new Outer();
Outer.Inner i = outer.new Inner();
```

## Lambda vs anonymous class
A lambda only works for functional interfaces; an anonymous class can implement any interface or extend a class, keep state, and its `this` refers to itself (in a lambda `this` is the enclosing object).

## Examples

### Example 1: Static nested and inner classes  ([`Example1.java`](Example1.java))

```java
import java.util.Iterator;

class Playlist implements Iterable<String> {
    static class Song {                             // static nested: no link to a Playlist object
        final String title;
        final int seconds;
        Song(String t, int s) { title = t; seconds = s; }
    }

    private final Song[] songs;
    private final String owner;

    Playlist(String owner, Song... songs) { this.owner = owner; this.songs = songs; }

    class SongIterator implements Iterator<String> {    // inner: uses the outer object's fields
        private int index = 0;
        public boolean hasNext() { return index < songs.length; }
        public String next() {
            Song s = songs[index++];
            return String.format("%s's #%d %s (%d:%02d)", Playlist.this.owner, index, s.title, s.seconds / 60, s.seconds % 60);
        }
    }

    public Iterator<String> iterator() { return new SongIterator(); }
}

public class Example1 {
    public static void main(String[] args) {
        Playlist.Song s1 = new Playlist.Song("Morning Raga", 412);
        Playlist p = new Playlist("Prasanna", s1, new Playlist.Song("Lo-fi Study", 185), new Playlist.Song("Monsoon", 254));
        for (String line : p) System.out.println(line);

        Playlist.SongIterator it = p.new SongIterator();     // creating an inner object from outside
        System.out.println("first again: " + it.next());
    }
}
```

### Example 2: Local and anonymous classes  ([`Example2.java`](Example2.java))

```java
import java.util.Arrays;
import java.util.Comparator;

public class Example2 {
    interface Alarm { void raise(String msg); }

    public static void main(String[] args) {
        String site = "Substation-3";                      // effectively final, used by both classes below

        class Reading {                                    // local class
            final String tag; final double value;
            Reading(String t, double v) { tag = t; value = v; }
            @Override public String toString() { return site + ":" + tag + "=" + value; }
        }

        Reading[] r = {new Reading("T1", 71.5), new Reading("T2", 64.0), new Reading("T3", 88.2)};

        Arrays.sort(r, new Comparator<Reading>() {         // anonymous class implementing Comparator
            @Override public int compare(Reading a, Reading b) { return Double.compare(b.value, a.value); }
        });
        System.out.println(Arrays.toString(r));

        Alarm alarm = new Alarm() {                        // anonymous class with its own state
            private int raised = 0;
            @Override public void raise(String msg) { System.out.println("ALARM #" + (++raised) + " " + msg); }
        };
        for (Reading x : r) if (x.value > 70) alarm.raise(x + " above 70 C");
    }
}
```

### Example 3: Anonymous class vs lambda: what does this mean?  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    private final String name = "outer Example3 object";

    void demo() {
        Runnable anonymous = new Runnable() {
            private final String name = "anonymous object";
            @Override public void run() { System.out.println("anonymous: this.name = " + this.name); }
        };
        Runnable lambda = () -> System.out.println("lambda:    this.name = " + this.name);
        anonymous.run();
        lambda.run();
        System.out.println("anonymous class file name looks like " + anonymous.getClass().getName());
    }

    public static void main(String[] args) {
        new Example3().demo();
    }
}
```

## Practice

1. Write a `LinkedList` class with a private static nested `Node` class.
2. Create an inner class `Engine` in `Car` that reads the car's fuel level.
3. Replace an anonymous `Comparator` with a lambda.
4. Why can't a static nested class access instance fields of the outer class?

---

[⬅ Day 054](../Day-054-The-Object-Class-toString-equals-and-hashCode/README.md) · [🏠 Home](../README.md) · [Day 056 ➡](../Day-056-Enums/README.md)
