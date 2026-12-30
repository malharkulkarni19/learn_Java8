package LearnJava8.DateAndTimeAPI;

import java.time.LocalDate;
import java.time.Period;

/**
 * Demonstrates Java 8's {@link Period} API (part of {@code java.time}), which measures
 * a date-based amount of time (years, months, and days) between two {@link LocalDate} instances.
 *
 * <p>Note: Use {@link Period} for calendar/date-based spans (years, months, days)
 * and {@link java.time.Duration} for machine/time-based spans (hours, minutes, seconds, nanos).</p>
 */
public class PeroidCalc {
    public static void main(String[] args) {
        // Obtains the current date from the system clock (e.g., 2026-12-30)
        LocalDate now = LocalDate.now();

        // Creates a specific LocalDate representing December 31, 2014
        LocalDate then = LocalDate.of(2014, 12, 31);

        // Calculates the period from 'now' to 'then' in ISO-8601 format (P[y]Y[m]M[d]D).
        // Because 'then' is earlier than 'now', the resulting period is negative (e.g., P-11Y-11M-30D).
        // Tip: Pass the earlier date first (Period.between(then, now)) for a positive period.
        System.out.println(Period.between(now, then));
    }
}