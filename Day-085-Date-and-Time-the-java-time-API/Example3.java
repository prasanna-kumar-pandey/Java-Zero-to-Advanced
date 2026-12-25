// Day 085 · Date and Time: the java.time API
// Formatting, parsing and an EMI due-date schedule
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class Example3 {
    public static void main(String[] args) {
        DateTimeFormatter indian = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter pretty = DateTimeFormatter.ofPattern("EEE, dd MMM yyyy 'at' hh:mm a", Locale.ENGLISH);
        LocalDateTime dt = LocalDateTime.of(2026, 11, 26, 16, 5);
        System.out.println(dt.format(pretty) + " | ISO " + dt + " | " + dt.format(DateTimeFormatter.ISO_DATE));

        LocalDate d = LocalDate.parse("15/08/2027", indian);
        System.out.println("parsed " + d + " which is a " + d.getDayOfWeek());
        try {
            LocalDate.parse("31/02/2027", indian);
        } catch (DateTimeParseException e) {
            System.out.println("invalid date rejected: " + e.getParsedString());
        }

        LocalDate firstDue = LocalDate.of(2026, 1, 31);
        StringBuilder sb = new StringBuilder("EMI due dates: ");
        for (int m = 0; m < 6; m++) sb.append(firstDue.plusMonths(m).format(DateTimeFormatter.ofPattern("dd MMM", Locale.ENGLISH))).append("  ");
        System.out.println(sb.toString().trim() + "   (plusMonths clamps to month end)");
    }
}
