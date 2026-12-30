package LearnJava8.DateAndTimeAPI;

import java.time.LocalDate;

/**
 * Demonstrates Java 8's {@link LocalDate} API (part of {@code java.time}), which represents
 * an immutable date (year-month-day) without time-of-day or time-zone information.
 */
public class LocalDateCalc {
    public static void main(String[] args) {
        // Obtains the current date from the system clock in the default time-zone (ISO format: YYYY-MM-DD)
        LocalDate now = LocalDate.now();
        System.out.println(now);

        // Extracts individual date components as primitive ints
        int dayOfMonth = now.getDayOfMonth(); // Day of month (1 to 31)
        int month = now.getMonthValue();      // Month number (1 to 12; use getMonth() for Month enum)
        int year = now.getYear();             // Four-digit year
        System.out.println(dayOfMonth);
        System.out.println(month);
        System.out.println(year);

        // LocalDate is immutable: minusDays() returns a NEW LocalDate instance without modifying 'now'.
        // Note: Variable is named 'yesterday', though minusDays(10) subtracts 10 days (use minusDays(1) for yesterday).
        LocalDate yesterday = now.minusDays(10);
        System.out.println(yesterday);

        // Returns a new LocalDate 1 month prior to 'now'
        LocalDate lastMonth = now.minusMonths(1);
        System.out.println(lastMonth);

        // Chronological comparison: checks if 'now' is strictly after 'lastMonth' -> true
        if (now.isAfter(lastMonth)) {
            System.out.println("Yes Bro!");
        }
    }
}