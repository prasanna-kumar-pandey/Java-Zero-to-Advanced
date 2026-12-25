// Day 095 · Race Conditions, synchronized and volatile
// A thread-safe bank account with synchronized blocks
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static class Account {
        private final String id;
        private double balance;
        private final List<String> history = new ArrayList<>();
        private final Object lock = new Object();         // private lock object

        Account(String id, double balance) { this.id = id; this.balance = balance; }

        boolean withdraw(double amount) {
            synchronized (lock) {                           // check-then-act must be atomic
                if (balance < amount) return false;
                balance -= amount;
                history.add("-" + amount);
                return true;
            }
        }

        void deposit(double amount) {
            synchronized (lock) { balance += amount; history.add("+" + amount); }
        }

        double balance() { synchronized (lock) { return balance; } }
        int transactions() { synchronized (lock) { return history.size(); } }
    }

    public static void main(String[] args) throws InterruptedException {
        Account acc = new Account("SB-1", 10_000);
        int[] approved = new int[4];
        Thread[] atms = new Thread[4];
        for (int i = 0; i < 4; i++) {
            final int id = i;
            atms[i] = new Thread(() -> { for (int k = 0; k < 50; k++) if (acc.withdraw(100)) approved[id]++; });
            atms[i].start();
        }
        Thread salary = new Thread(() -> { for (int k = 0; k < 20; k++) acc.deposit(250); });
        salary.start();
        for (Thread t : atms) t.join();
        salary.join();
        int totalApproved = approved[0] + approved[1] + approved[2] + approved[3];
        System.out.println("withdrawals approved: " + totalApproved + ", final balance " + acc.balance());
        System.out.println("balance check: 10000 + 20*250 - approved*100 = " + (10_000 + 5000 - totalApproved * 100) + ", transactions " + acc.transactions());
    }
}
