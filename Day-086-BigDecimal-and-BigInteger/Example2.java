// Day 086 · BigDecimal and BigInteger
// A GST invoice and a loan schedule with BigDecimal
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Example2 {
    static BigDecimal money(String s) { return new BigDecimal(s); }

    public static void main(String[] args) {
        String[][] items = {{"Smart meter", "2", "3499.50", "18"}, {"Solar charge controller", "1", "5899.00", "12"}, {"Cable tray (m)", "15", "212.75", "18"}};
        BigDecimal net = BigDecimal.ZERO, tax = BigDecimal.ZERO;
        for (String[] it : items) {
            BigDecimal line = money(it[2]).multiply(new BigDecimal(it[1]));
            BigDecimal gst = line.multiply(new BigDecimal(it[3])).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            net = net.add(line);
            tax = tax.add(gst);
            System.out.printf("%-24s %2s x %9s = %10s  GST %2s%% %9s%n", it[0], it[1], it[2], line.setScale(2, RoundingMode.HALF_UP), it[3], gst);
        }
        System.out.println("net " + net.setScale(2, RoundingMode.HALF_UP) + " + GST " + tax + " = " + net.add(tax).setScale(2, RoundingMode.HALF_UP));

        BigDecimal balance = money("200000"), monthlyRate = money("0.0075"), emi = money("6360.20");
        for (int m = 1; m <= 3; m++) {
            BigDecimal interest = balance.multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
            BigDecimal principal = emi.subtract(interest);
            balance = balance.subtract(principal);
            System.out.printf("month %d: interest %8s principal %8s balance %10s%n", m, interest, principal, balance);
        }
    }
}
