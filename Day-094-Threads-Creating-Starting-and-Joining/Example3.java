// Day 094 · Threads: Creating, Starting and Joining
// Thread states, sleep, interrupt and daemon threads
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(10_000);
                System.out.println("  woke up normally");
            } catch (InterruptedException e) {
                System.out.println("  interrupted while sleeping -> cleaning up and stopping");
            }
        });
        System.out.println("before start: " + sleeper.getState());
        sleeper.start();
        Thread.sleep(100);
        System.out.println("while sleeping: " + sleeper.getState());
        sleeper.interrupt();                    // the polite way to ask a thread to stop
        sleeper.join();
        System.out.println("after join: " + sleeper.getState() + ", alive " + sleeper.isAlive());

        Thread heartbeat = new Thread(() -> {
            while (true) {
                try { Thread.sleep(50); } catch (InterruptedException e) { return; }
            }
        });
        heartbeat.setDaemon(true);              // daemon threads don't keep the JVM running
        heartbeat.start();
        System.out.println("daemon? " + heartbeat.isDaemon() + " -> the program can end while it still runs");
    }
}
