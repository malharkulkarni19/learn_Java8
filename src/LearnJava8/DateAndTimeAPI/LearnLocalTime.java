package LearnJava8.DateAndTimeAPI;

import java.time.LocalTime;

/**
 * Demonstrates Java 8's {@link LocalTime} API (part of {@code java.time}), which represents
 * an immutable time-of-day (hour-minute-second-nanosecond) without date or time-zone information.
 */
public class LearnLocalTime {
    public static void main(String[] args) {
        // Obtains the current time from the system clock in the default time-zone (ISO format: HH:mm:ss.SSSSSSSSS)
        LocalTime now = LocalTime.now();
        System.out.println(now);

        // Extracts individual time components as primitive ints
        int hour = now.getHour();     // Hour of day (0 to 23)
        int minute = now.getMinute(); // Minute of hour (0 to 59)
        int second = now.getSecond(); // Second of minute (0 to 59)
        int nano = now.getNano();     // Nanosecond of second (0 to 999,999,999)
        System.out.println(hour);
        System.out.println(minute);
        System.out.println(second);
        System.out.println(nano);

        // Creates a specific LocalTime instance using factory method of(hour, minute, second)
        // Prints: 14:09:22
        LocalTime localTime = LocalTime.of(14, 9, 22);
        System.out.println(localTime);

        // Parses a String in ISO-8601 format (HH:mm:ss) into a LocalTime object
        // Prints: 11:23:43
        String time = "11:23:43";
        System.out.println(LocalTime.parse(time));

        // LocalTime is immutable: minusHours() returns a NEW LocalTime instance 1 hour earlier
        // without modifying 'now'
        LocalTime localTime1 = now.minusHours(1);
        System.out.println(localTime1);

        // Chronological comparison: checks if 'now' is strictly after 'localTime1' -> true
        // (Note: wraps around midnight, so between 00:00 and 00:59, minusHours(1) will be 23:xx and this returns false)
        if (now.isAfter(localTime1)) {
            System.out.println("Yes bro!");
        }
    }
}