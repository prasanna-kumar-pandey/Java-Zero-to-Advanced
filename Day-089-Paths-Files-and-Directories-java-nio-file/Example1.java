// Day 089 · Paths, Files and Directories (java.nio.file)
// Creating, inspecting, copying, moving and deleting files
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
