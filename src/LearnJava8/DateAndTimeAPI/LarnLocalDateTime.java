package LearnJava8.DateAndTimeAPI;

import java.time.LocalDateTime;

/**
 * Demonstrates Java 8's {@link LocalDateTime} API (part of {@code java.time}), which combines
 * {@link java.time.LocalDate} and {@link java.time.LocalTime} into an immutable date-time object
 * without time-zone information.
 */
public class LarnLocalDateTime {
    public static void main(String[] args) {
        // Obtains the current date and time from the system clock in the default time-zone
        // Default ISO-8601 format: YYYY-MM-DDTHH:mm:ss.SSSSSSSSS
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        // Parses an ISO-8601 date-time String into a LocalDateTime object.
        // The 'T' separates the date portion (2026-12-31) from the time portion (12:45:12).
        LocalDateTime parse = LocalDateTime.parse("2026-12-31T12:45:12");
        System.out.println(parse);
    }
}