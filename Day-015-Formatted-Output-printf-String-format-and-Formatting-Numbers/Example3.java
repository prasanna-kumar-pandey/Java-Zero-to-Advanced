// Day 015 · Formatted Output: printf, String.format and Formatting Numbers
// Locales, Indian number grouping and currency
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Example3 {
    /** Indian digit grouping: last 3 digits, then groups of 2 (1,23,45,678.90). */
    static String indian(double value) {
        String s = String.format(Locale.US, "%.2f", Math.abs(value));
        String whole = s.substring(0, s.indexOf('.')), frac = s.substring(s.indexOf('.'));
        StringBuilder out = new StringBuilder();
        int len = whole.length();
        for (int i = 0; i < len; i++) {
            out.append(whole.charAt(i));
            int left = len - 1 - i;                       /* digits still to come */
            if (left > 0 && (left == 3 || (left > 3 && (left - 3) % 2 == 0))) out.append(',');
        }
        return (value < 0 ? "-" : "") + out + frac;
    }

    public static void main(String[] args) {
        double amount = 12345678.9;
        System.out.println("US      : " + String.format(Locale.US, "%,.2f", amount));
        System.out.println("Germany : " + String.format(Locale.GERMANY, "%,.2f", amount));
        System.out.println("India   : " + indian(amount) + "  (helper method)");
        System.out.println("Currency: " + "\u20B9" + indian(amount));
        System.out.println("Percent : " + NumberFormat.getPercentInstance(Locale.US).format(0.875));
        System.out.println("Pattern : " + new DecimalFormat("#,##0.000").format(3.14159));
        System.out.println("Joined  : " + String.join(" | ", "R", "Y", "B"));
    }
}
