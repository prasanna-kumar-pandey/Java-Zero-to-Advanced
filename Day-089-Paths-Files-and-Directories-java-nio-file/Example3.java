// Day 089 · Paths, Files and Directories (java.nio.file)
// The legacy java.io.File class and temporary files
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
