// Day 089 · Paths, Files and Directories (java.nio.file)
// Listing and walking directory trees
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
