// Day 003 · Your First Program: Structure of a Java Program
// Several classes in one file
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Only ONE class may be public, and it gives the file its name.
class Greeter {
    String greet(String who) {
        return "Namaste, " + who + "!";
    }
}

class Farewell {
    String bye(String who) {
        return "Phir milenge, " + who + ".";
    }
}

public class Example3 {
    public static void main(String[] args) {
        Greeter g = new Greeter();
        Farewell f = new Farewell();
        System.out.println(g.greet("Java learner"));
        System.out.println(f.bye("Java learner"));
    }
}
