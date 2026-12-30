package LearnJava8.DateAndTimeAPI;

import java.time.Instant;

/**
 * Demonstrates Java 8's {@link Instant} API (part of {@code java.time}), which represents
 * an immutable point in time on the UTC timeline (machine-readable timestamp with nanosecond precision),
 * contrasted with the legacy {@code System.currentTimeMillis()} approach.
 */
public class TimeInstints {
    public static void main(String[] args) {
        // Legacy approach: returns the number of milliseconds elapsed since the Unix epoch
        // (January 1, 1970, 00:00:00 UTC) as a primitive long.
        long l = System.currentTimeMillis();
        System.out.println(l);

        // Java 8+ approach: obtains the current timestamp in UTC with up to nanosecond precision.
        // Always uses UTC (ISO-8601 format ending in 'Z', e.g., 2026-12-30T05:56:00.123456789Z).
        Instant now = Instant.now();
        System.out.println(now);
    }
}