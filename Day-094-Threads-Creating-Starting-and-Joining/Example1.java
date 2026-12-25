// Day 094 · Threads: Creating, Starting and Joining
// Three ways to create a thread, and start vs run
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static class Downloader extends Thread {
        Downloader(String name) { super(name); }
        @Override public void run() { System.out.println("  " + getName() + " running in its own thread"); }
    }

    static class Uploader implements Runnable {
        @Override public void run() { System.out.println("  uploader running in " + Thread.currentThread().getName()); }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread a = new Downloader("downloader");
        Thread b = new Thread(new Uploader(), "uploader-thread");
        Thread c = new Thread(() -> System.out.println("  lambda task in " + Thread.currentThread().getName()), "lambda-thread");
        a.start(); a.join();                  // join one by one so the output order is fixed
        b.start(); b.join();
        c.start(); c.join();

        Thread d = new Thread(() -> System.out.println("  run() called directly executes in " + Thread.currentThread().getName()));
        d.run();                              // no new thread! runs in main
        System.out.println("main finished, state of a: " + a.getState());
    }
}
