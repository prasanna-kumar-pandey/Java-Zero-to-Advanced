# Day 085 · Date and Time: the java.time API

_Useful Java APIs_

## Modern date/time (Java 8), immutable and thread-safe
| Class | Holds | Example |
|-------|-------|---------|
| `LocalDate` | date | 2026-11-26 |
| `LocalTime` | time | 14:30:15 |
| `LocalDateTime` | date + time, no zone | 2026-11-26T14:30 |
| `ZonedDateTime` | with a time zone | 2026-11-26T14:30+05:30[Asia/Kolkata] |
| `Instant` | a point on the UTC timeline | for timestamps, logs |
| `Duration` | time-based amount | PT2H30M |
| `Period` | date-based amount | P1Y2M10D |
| `DayOfWeek`, `Month`, `Year`, `YearMonth` | | |

## Common operations
`now()`, `of(...)`, `parse("2026-11-26")`, `plusDays`, `minusMonths`, `withDayOfMonth`, `getDayOfWeek()`, `isBefore`, `isAfter`, `isLeapYear()`, `ChronoUnit.DAYS.between(a, b)`, `Period.between`, `Duration.between`, `TemporalAdjusters.lastDayOfMonth()`.

## Formatting and parsing
```java
DateTimeFormatter f = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
String s = dt.format(f);
LocalDate d = LocalDate.parse("26/11/2026", DateTimeFormatter.ofPattern("dd/MM/yyyy"));
```
Old classes (`Date`, `Calendar`, `SimpleDateFormat`) are mutable and error-prone — avoid them in new code.

## Examples

### Example 1: Creating, adjusting and comparing dates  ([`Example1.java`](Example1.java))

```java
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

public class Example1 {
    public static void main(String[] args) {
        LocalDate today = LocalDate.of(2026, 11, 26);                 // LocalDate.now() in real programs
        LocalDate exam = LocalDate.parse("2026-12-14");
        System.out.println("today " + today + " is a " + today.getDayOfWeek() + ", day " + today.getDayOfYear() + " of the year");
        System.out.println("days until exam: " + ChronoUnit.DAYS.between(today, exam) + ", weeks: " + ChronoUnit.WEEKS.between(today, exam));
        System.out.println("plus 45 days: " + today.plusDays(45) + ", minus 3 months: " + today.minusMonths(3));
        System.out.println("last day of month: " + today.with(TemporalAdjusters.lastDayOfMonth())
                + ", next Monday: " + today.with(TemporalAdjusters.next(DayOfWeek.MONDAY))
                + ", first Sunday of next month: " + today.plusMonths(1).with(TemporalAdjusters.firstInMonth(DayOfWeek.SUNDAY)));
        LocalDate birth = LocalDate.of(1998, 1, 13);
        Period age = Period.between(birth, today);
        System.out.println("age: " + age.getYears() + " years " + age.getMonths() + " months " + age.getDays() + " days");
        System.out.println("2028 leap? " + LocalDate.of(2028, 1, 1).isLeapYear() + ", exam after today? " + exam.isAfter(today));
    }
}
```

### Example 2: Time, Duration, time zones and Instant  ([`Example2.java`](Example2.java))

```java
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class Example2 {
    public static void main(String[] args) {
        LocalTime start = LocalTime.of(9, 15), end = LocalTime.of(17, 40);
        Duration shift = Duration.between(start, end);
        System.out.println("shift " + shift + " = " + shift.toHours() + " h " + shift.toMinutesPart() + " min");
        System.out.println("break at " + start.plusHours(4).plusMinutes(5) + ", is 12:00 inside the shift? " + (LocalTime.NOON.isAfter(start) && LocalTime.NOON.isBefore(end)));

        LocalDateTime meeting = LocalDateTime.of(2026, 11, 27, 18, 30);
        ZonedDateTime india = meeting.atZone(ZoneId.of("Asia/Kolkata"));
        System.out.println("India   : " + india);
        System.out.println("London  : " + india.withZoneSameInstant(ZoneId.of("Europe/London")));
        System.out.println("New York: " + india.withZoneSameInstant(ZoneId.of("America/New_York")).toLocalDateTime());

        Instant t0 = Instant.parse("2026-11-26T08:00:00Z");
        Instant t1 = t0.plus(Duration.ofMinutes(90)).plusSeconds(15);
        System.out.println("instants " + t0 + " -> " + t1 + ", seconds between " + Duration.between(t0, t1).getSeconds());
        System.out.println("epoch seconds of t0: " + t0.getEpochSecond());
    }
}
```

### Example 3: Formatting, parsing and an EMI due-date schedule  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Print a calendar for any month (like the `cal` command).
2. Calculate how many working days (Mon–Fri) are between two dates.
3. Convert a flight's departure time in Delhi to its arrival time zone given a duration.
4. Parse "2026-11-26 18:45" and print it as "26 Nov, 6:45 PM".

---

[⬅ Day 084](../Day-084-Functional-Programming-Practice-Pipelines-and-Higher-Order-Functions/README.md) · [🏠 Home](../README.md) · [Day 086 ➡](../Day-086-BigDecimal-and-BigInteger/README.md)
