// Day 085 · Date and Time: the java.time API
// Time, Duration, time zones and Instant
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
