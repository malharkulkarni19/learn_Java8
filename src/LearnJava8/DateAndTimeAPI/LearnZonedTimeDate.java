package LearnJava8.DateAndTimeAPI;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

/**
 * Demonstrates Java 8's {@link ZonedDateTime} and {@link ZoneId} APIs (part of {@code java.time}),
 * which represent an immutable date-time with a time-zone and UTC offset.
 */
public class LearnZonedTimeDate {
    public static void main(String[] args) {
        // Obtains the current date-time with the system's default time-zone (e.g., Asia/Kolkata +05:30)
        // Format: YYYY-MM-DDTHH:mm:ss.SSSSSSSSS+offset[Region/City]
        ZonedDateTime India = ZonedDateTime.now();
        System.out.println(India);

        // Obtains the current date-time in a specific time-zone using ZoneId.of("Region/City")
        ZonedDateTime America = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println(America);

        // Retrieves the complete set of available IANA time-zone IDs supported by the JVM (~600 zones)
        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();
        System.out.println(availableZoneIds.size());
        // availableZoneIds.forEach(System.out::println);

        // Creates a specific ZonedDateTime using factory method:
        // of(year, month, dayOfMonth, hour, minute, second, nanoOfSecond, zoneId)
        // Note: Automatically applies the correct UTC offset for that date (e.g., -05:00 EST in November)
        ZonedDateTime nycTime = ZonedDateTime.of(2023, 11, 21, 16, 59, 12, 45, ZoneId.of("America/New_York"));
        System.out.println(nycTime);
    }
}