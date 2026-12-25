// Day 088 · Locale, NumberFormat and Properties Files
// Formatting numbers and currency for different locales
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Example1 {
    public static void main(String[] args) {
        double amount = 12_345_678.456;
        Locale india = Locale.of("en", "IN");
        System.out.println("India   : " + NumberFormat.getCurrencyInstance(india).format(amount));
        System.out.println("US      : " + NumberFormat.getCurrencyInstance(Locale.US).format(amount));
        System.out.println("Germany : " + NumberFormat.getCurrencyInstance(Locale.GERMANY).format(amount));
        System.out.println("Japan   : " + NumberFormat.getCurrencyInstance(Locale.JAPAN).format(amount));
        System.out.println("percent : " + NumberFormat.getPercentInstance().format(0.256));
        System.out.println("compact : " + NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.SHORT).format(amount)
                + " / " + NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.LONG).format(4_500_000_000L));
        System.out.println("DecimalFormat #,##0.00 : " + new DecimalFormat("#,##0.00").format(amount));
        System.out.println("DecimalFormat 0.###E0  : " + new DecimalFormat("0.###E0").format(amount));
        System.out.println("German %,.2f           : " + String.format(Locale.GERMANY, "%,.2f", amount));
    }
}
