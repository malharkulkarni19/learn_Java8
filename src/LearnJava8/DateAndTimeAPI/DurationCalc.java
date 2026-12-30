package LearnJava8.DateAndTimeAPI;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Demonstrates Java 8's {@link Duration} API (part of {@code java.time}), which measures
 * a time-based amount of time (seconds and nanoseconds) between two temporal instants.
 *
 * <p>Note: Use {@link Duration} for machine/time-based spans (hours, minutes, seconds, nanos)
 * and {@link java.time.Period} for date-based spans (years, months, days).</p>
 */
public class DurationCalc {
    public static void main(String[] args) throws InterruptedException {
        // Capture two UTC timestamps back-to-back
        Instant now = Instant.now();
        Thread.sleep(5000);
        Instant later = Instant.now();

        // Calculates the elapsed duration between 'now' and 'later' (ISO-8601 format: PT...S, e.g., PT0S)
        Duration between = Duration.between(now, later);

        // Creates a Duration representing exactly 11 minutes using Duration.of(amount, ChronoUnit)
        // Prints in ISO-8601 format: PT11M
        Duration duration = Duration.of(11, ChronoUnit.MINUTES);

        System.out.println(between);
        System.out.println(duration);

        // Compares 'between' with 'duration':
        // Returns -1 if 'between' < 'duration', 0 if equal, or +1 if 'between' > 'duration'.
        // Since the two back-to-back instants are far less than 11 minutes apart, this prints: -1
        int compareTo = between.compareTo(duration);
        System.out.println(compareTo);
    }
}