# Day 089 · Paths, Files and Directories (java.nio.file)

_File Handling and I/O_

## Path: a location
```java
Path p = Path.of("data", "readings.csv");      // data/readings.csv (Java 11; older: Paths.get)
p.getFileName(); p.getParent(); p.toAbsolutePath(); p.resolve("sub"); p.normalize();
```

## Files: static helpers
| Task | Method |
|------|--------|
| exists / type | `exists`, `isDirectory`, `isRegularFile`, `size`, `getLastModifiedTime` |
| create | `createFile`, `createDirectory`, `createDirectories`, `createTempFile` |
| copy / move / delete | `copy(a, b, REPLACE_EXISTING)`, `move`, `delete`, `deleteIfExists` |
| small files | `readString`, `writeString`, `readAllLines`, `write(path, lines)` |
| big files | `lines(path)` (stream), `newBufferedReader`, `newBufferedWriter` |
| list | `list(dir)`, `walk(dir)`, `find(...)` |

All methods throw `IOException` (checked). Close directory and line streams with try-with-resources.

## The old java.io.File
Still found in old code (`new File("a.txt").exists()`); `file.toPath()` converts to the modern API.

## Examples

### Example 1: Creating, inspecting, copying, moving and deleting files  ([`Example1.java`](Example1.java))

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Example1 {
    public static void main(String[] args) throws IOException {
        Path dir = Path.of("workspace", "reports");
        Files.createDirectories(dir);                                  // like mkdir -p
        Path file = dir.resolve("summary.txt");
        Files.writeString(file, "Feeder F1: 412 kWh\nFeeder F2: 298 kWh\n");

        System.out.println("path        : " + file);
        System.out.println("file name   : " + file.getFileName() + ", parent " + file.getParent());
        System.out.println("exists      : " + Files.exists(file) + ", regular file " + Files.isRegularFile(file) + ", dir " + Files.isDirectory(dir));
        System.out.println("size        : " + Files.size(file) + " bytes");
        System.out.println("absolute    : " + file.toAbsolutePath().isAbsolute());
        System.out.println("normalize   : " + Path.of("workspace/./reports/../reports/summary.txt").normalize());

        Path copy = Files.copy(file, dir.resolve("summary-copy.txt"), StandardCopyOption.REPLACE_EXISTING);
        Path moved = Files.move(copy, dir.resolve("archive.txt"), StandardCopyOption.REPLACE_EXISTING);
        System.out.println("copied and moved to " + moved.getFileName() + ", copy still exists? " + Files.exists(copy));

        Files.delete(moved);
        Files.delete(file);
        Files.delete(dir);
        Files.delete(dir.getParent());
        System.out.println("cleaned up, workspace exists? " + Files.exists(Path.of("workspace")) + ", deleteIfExists on missing: " + Files.deleteIfExists(file));
    }
}
```

### Example 2: Listing and walking directory trees  ([`Example2.java`](Example2.java))

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

public class Example2 {
    public static void main(String[] args) throws IOException {
        Path root = Path.of("project");
        for (String f : new String[] {"src/App.java", "src/util/Maths.java", "docs/README.md", "docs/img/logo.svg", "build.gradle"}) {
            Path p = root.resolve(f);
            Files.createDirectories(p.getParent());
            Files.writeString(p, "x".repeat(f.length() * 10));
        }

        try (Stream<Path> top = Files.list(root)) {
            System.out.println("top level: " + top.map(p -> p.getFileName().toString()).sorted().toList());
        }
        try (Stream<Path> all = Files.walk(root)) {
            all.sorted().forEach(p -> {
                int depth = root.relativize(p).getNameCount();
                System.out.println("  ".repeat(depth) + (Files.isDirectory(p) ? "[" + p.getFileName() + "]" : p.getFileName()));
            });
        }
        try (Stream<Path> java = Files.find(root, 10, (p, attr) -> p.toString().endsWith(".java"))) {
            System.out.println("java files: " + java.map(root::relativize).sorted().toList());
        }
        long total;
        try (Stream<Path> all = Files.walk(root)) {
            total = all.filter(Files::isRegularFile).mapToLong(p -> p.toFile().length()).sum();
        }
        System.out.println("total size " + total + " bytes");

        try (Stream<Path> all = Files.walk(root)) {                        // delete deepest first
            all.sorted(Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        }
        System.out.println("deleted, exists? " + Files.exists(root));
    }
}
```

### Example 3: The legacy java.io.File class and temporary files  ([`Example3.java`](Example3.java))

```java
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example3 {
    public static void main(String[] args) throws IOException {
        File f = new File("legacy-notes.txt");
        System.out.println("createNewFile: " + f.createNewFile() + ", exists " + f.exists() + ", canWrite " + f.canWrite());
        Files.writeString(f.toPath(), "old API, converted with toPath()");     // bridge to NIO
        System.out.println("length " + f.length() + ", name " + f.getName() + ", isFile " + f.isFile());
        System.out.println("delete: " + f.delete());

        Path temp = Files.createTempFile("meter-", ".tmp");
        Files.writeString(temp, "temporary data");
        System.out.println("temp file name pattern ok: " + temp.getFileName().toString().matches("meter-.*\\.tmp") + ", content: " + Files.readString(temp));
        Files.delete(temp);
    }
}
```

## Practice

1. Create a folder structure `year/month/day` for today's date.
2. Print all `.txt` files in a folder tree with their sizes.
3. Write a program that copies a folder recursively.
4. What is the difference between `Files.list` and `Files.walk`?

---

[⬅ Day 088](../Day-088-Locale-NumberFormat-and-Properties-Files/README.md) · [🏠 Home](../README.md) · [Day 090 ➡](../Day-090-Reading-and-Writing-Text-Files/README.md)
