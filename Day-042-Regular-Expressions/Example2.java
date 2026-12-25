// Day 042 · Regular Expressions
// Pattern and Matcher: extracting data with groups
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Example2 {
    public static void main(String[] args) {
        String log = """
                2026-11-20 10:15:02 METER-07 V=231.4 I=12.80 status=OK
                2026-11-20 10:15:07 METER-12 V=219.9 I=31.05 status=LOW_VOLTAGE
                2026-11-20 10:15:12 METER-07 V=246.2 I=11.10 status=HIGH_VOLTAGE
                """;
        Pattern p = Pattern.compile("(?<time>\\d{2}:\\d{2}:\\d{2}) (?<meter>METER-\\d+) V=(?<v>[\\d.]+) I=(?<i>[\\d.]+) status=(?<status>\\w+)");
        Matcher m = p.matcher(log);
        while (m.find()) {
            double power = Double.parseDouble(m.group("v")) * Double.parseDouble(m.group("i"));
            System.out.printf("%s %-9s %7.1f W  %s%n", m.group("time"), m.group("meter"), power, m.group("status"));
        }

        Matcher words = Pattern.compile("\\b[Vv]\\w*").matcher("Voltage varies, but the value is valid");
        StringBuilder found = new StringBuilder();
        while (words.find()) found.append(words.group()).append("@").append(words.start()).append(' ');
        System.out.println("words starting with v: " + found);
    }
}
