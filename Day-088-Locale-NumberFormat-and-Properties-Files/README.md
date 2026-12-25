# Day 088 · Locale, NumberFormat and Properties Files

_Useful Java APIs_

## Locale-aware formatting
```java
NumberFormat.getCurrencyInstance(Locale.of("en", "IN")).format(1234567.5)   // ₹12,34,567.50
NumberFormat.getPercentInstance().format(0.256)                              // 26%
NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.SHORT)   // 1.2M (Java 12)
String.format(Locale.GERMANY, "%,.2f", 1234.5)                               // 1.234,50
```
`Locale.of(...)` is Java 19+; older code uses `new Locale("en", "IN")`. Note: the JDK's en-IN format gives the rupee symbol but **western grouping** (12,345,678); for lakh/crore grouping (1,23,45,678) use the small helper from the printf day or a library such as ICU4J.

## DecimalFormat
`new DecimalFormat("#,##0.00")`, `"0.###E0"`, `"00.0%"` — custom number patterns.

## Properties
Key=value configuration files (`config.properties`):
```java
Properties p = new Properties();
p.load(reader);                     // read
p.getProperty("db.url", "default");
p.setProperty("theme", "dark");
p.store(writer, "comment");         // write
```
`System.getProperties()` is itself a Properties object.

## Examples

### Example 1: Formatting numbers and currency for different locales  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Reading and writing a Properties configuration  ([`Example2.java`](Example2.java))

```java
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Properties;

public class Example2 {
    public static void main(String[] args) throws IOException {
        String file = """
                # micro-grid controller settings
                grid.voltage=230
                grid.frequency=50
                battery.capacity.kwh=120
                mode=island
                """;
        Properties cfg = new Properties();
        cfg.load(new StringReader(file));                      // from a file: Files.newBufferedReader(path)
        double v = Double.parseDouble(cfg.getProperty("grid.voltage"));
        String mode = cfg.getProperty("mode");
        String logLevel = cfg.getProperty("log.level", "INFO");     // default when missing
        System.out.println("voltage " + v + ", mode " + mode + ", log level " + logLevel + ", keys " + cfg.stringPropertyNames().size());

        cfg.setProperty("mode", "grid-connected");
        cfg.setProperty("log.level", "DEBUG");
        StringWriter out = new StringWriter();
        cfg.store(out, "updated settings");
        long lines = out.toString().lines().filter(l -> !l.startsWith("#")).count();
        System.out.println("stored " + lines + " properties; mode is now " + cfg.getProperty("mode"));
    }
}
```

### Example 3: A multi-language message table with Locale and Map  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Print a salary in Indian, US and UK currency formats.
2. Write a settings class that loads defaults from a Properties object.
3. Format 0.000012345 in scientific notation with DecimalFormat.
4. Write a method that prints any amount with lakh/crore grouping (1,23,45,678.90).

---

[⬅ Day 087](../Day-087-Random-UUID-Objects-System-and-Runtime/README.md) · [🏠 Home](../README.md) · [Day 089 ➡](../Day-089-Paths-Files-and-Directories-java-nio-file/README.md)
