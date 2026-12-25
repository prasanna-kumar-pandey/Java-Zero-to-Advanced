// Day 039 · StringBuilder and StringBuffer
// Building a formatted table with StringBuilder
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String[] items = {"LED bulb 9W", "Ceiling fan", "Refrigerator", "Air conditioner"};
        double[] watts = {9, 75, 150, 1500};
        double[] hoursPerDay = {6, 10, 24, 5};

        StringBuilder table = new StringBuilder(512);
        String line = "+" + "-".repeat(18) + "+" + "-".repeat(9) + "+" + "-".repeat(13) + "+\n";
        table.append(line).append(String.format("|%-18s|%9s|%13s|%n", "Appliance", "Watts", "kWh / month")).append(line);
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            double kwh = watts[i] * hoursPerDay[i] * 30 / 1000;
            total += kwh;
            table.append(String.format("|%-18s|%9.0f|%13.1f|%n", items[i], watts[i], kwh));
        }
        table.append(line).append(String.format("|%-18s|%9s|%13.1f|%n", "TOTAL", "", total)).append(line);
        System.out.print(table);
    }
}
