// Day 018 · Decisions with if, else-if and Nested if
// Nested if and guard clauses: an ATM withdrawal check
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static String withdraw(double balance, double amount, boolean cardBlocked, int pinTries) {
        if (cardBlocked) return "card is blocked";
        if (pinTries >= 3) return "too many wrong PINs";
        if (amount <= 0 || amount % 100 != 0) return "amount must be a positive multiple of 100";
        if (amount > 20_000) return "daily limit is Rs 20,000";
        if (amount > balance - 500) return "insufficient balance (minimum Rs 500 must remain)";
        return "dispensed Rs " + (int) amount + ", new balance Rs " + (balance - amount);
    }

    public static void main(String[] args) {
        System.out.println(withdraw(12_000, 5_000, false, 0));
        System.out.println(withdraw(12_000, 5_050, false, 0));
        System.out.println(withdraw(12_000, 11_800, false, 0));
        System.out.println(withdraw(50_000, 25_000, false, 0));
        System.out.println(withdraw(50_000, 1_000, true, 0));
    }
}
