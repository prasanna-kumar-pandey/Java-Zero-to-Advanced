// Day 055 · Nested, Inner, Local and Anonymous Classes
// Anonymous class vs lambda: what does this mean?
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
