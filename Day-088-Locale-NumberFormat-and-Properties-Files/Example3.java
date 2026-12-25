// Day 088 · Locale, NumberFormat and Properties Files
// A multi-language message table with Locale and Map
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Map;

public class Example3 {
    static final Map<String, Map<String, String>> messages = Map.of(
        "en", Map.of("bill", "Your electricity bill is", "due", "Due date"),
        "hi", Map.of("bill", "Aapka bijli bill hai", "due", "Antim tithi"),
        "fr", Map.of("bill", "Votre facture d'electricite est de", "due", "Date limite"));

    public static void main(String[] args) {
        double bill = 2_437.5;
        Locale[] locales = {Locale.of("en", "IN"), Locale.of("hi", "IN"), Locale.FRANCE};
        for (Locale loc : locales) {
            Map<String, String> m = messages.get(loc.getLanguage());
            String money = NumberFormat.getCurrencyInstance(Locale.of("en", "IN")).format(bill);
            System.out.printf("[%s] %s %s. %s: %s%n", loc, m.get("bill"), money, m.get("due"), java.time.LocalDate.of(2026, 12, 10));
        }
        System.out.println("display name of hi-IN: " + Locale.of("hi", "IN").getDisplayName(Locale.ENGLISH));
    }
}
