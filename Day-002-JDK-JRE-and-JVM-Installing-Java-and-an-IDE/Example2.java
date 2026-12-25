// Day 002 · JDK, JRE and JVM: Installing Java and an IDE
// Reading environment variables like JAVA_HOME and PATH
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String javaHome = System.getenv("JAVA_HOME");
        System.out.println("JAVA_HOME is " + (javaHome == null ? "not set (fine if java works)" : "set"));

        String path = System.getenv("PATH");
        if (path != null) {
            String[] parts = path.split(java.io.File.pathSeparator);
            System.out.println("PATH has " + parts.length + " folders; the separator on this OS is '"
                    + java.io.File.pathSeparator + "'");
        }
        System.out.println("File separator on this OS: '" + java.io.File.separator + "'");
    }
}
