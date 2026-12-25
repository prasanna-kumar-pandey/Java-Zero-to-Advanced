// Day 039 · StringBuilder and StringBuffer
// StringBuffer is thread-safe, StringBuilder is not
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        StringBuffer safe = new StringBuffer();
        StringBuilder unsafe = new StringBuilder();
        Runnable task = () -> {
            for (int i = 0; i < 20_000; i++) {
                safe.append('x');
                synchronized (unsafe) { unsafe.append('x'); }   // without this lock characters can get lost
            }
        };
        Thread t1 = new Thread(task), t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("StringBuffer length : " + safe.length() + " (expected 40000)");
        System.out.println("StringBuilder length: " + unsafe.length() + " (correct only because we locked it)");
        System.out.println("equals trap: " + new StringBuilder("a").equals(new StringBuilder("a"))
                + ", compareTo: " + new StringBuilder("a").compareTo(new StringBuilder("a")));
    }
}
