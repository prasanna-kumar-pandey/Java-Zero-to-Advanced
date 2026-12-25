// Day 085 · Date and Time: the java.time API
// Creating, adjusting and comparing dates
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
