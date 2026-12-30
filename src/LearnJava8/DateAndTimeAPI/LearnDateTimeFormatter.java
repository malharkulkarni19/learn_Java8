package LearnJava8.DateAndTimeAPI;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Demonstrates Java 8's {@link DateTimeFormatter} API (part of {@code java.time.format})
 * for parsing custom-formatted Strings into {@link LocalDate}, {@link LocalTime},
 * {@link LocalDateTime}, and {@link ZonedDateTime} objects, and formatting them back to Strings.
 *
 * <h3>Pattern Reference (Case-Sensitive)</h3>
 * <pre>
 * Symbol | Meaning                               | Example
 * -------+---------------------------------------+-------------------
 * HH     | Hour of day (24-hour, 00-23)          | 16
 * hh     | Hour of day (12-hour, 01-12)          | 04
 * mm     | Minute of hour (00-59)                | 23
 * ss     | Second of minute (00-59)              | 45
 * SSS    | Milliseconds                          | 123
 * a      | AM/PM marker (pair with hh)           | PM
 * MM     | Month (01-12) -- uppercase 'M'!       | 02
 * dd     | Day of month (01-31)                  | 11
 * yyyy   | Four-digit year                       | 2022
 * XXX    | ISO UTC offset (e.g., +05:30 or Z)    | +05:30
 * VV     | Time-zone ID (Region/City)            | Asia/Kolkata
 * z      | Time-zone short name (e.g., IST, EST) | IST
 * </pre>
 */
public class LearnDateTimeFormatter {
    public static void main(String[] args) {
        // 1. Date only (dd/MM/yyyy)
        String s = "11/02/2022";
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate parse = LocalDate.parse(s, dateTimeFormatter);
        System.out.println(parse); // Prints: 2022-02-11 (default ISO format)

        // 2. Time only - 24-hour format (HH:mm:ss)
        String time24Str = "16:23:45";
        DateTimeFormatter time24Formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime time24 = LocalTime.parse(time24Str, time24Formatter);
        System.out.println(time24); // Prints: 16:23:45

        // 3. Time only - 12-hour format with AM/PM (hh:mm:ss a)
        // Locale.ENGLISH ensures uppercase "AM"/"PM" parses reliably on any system locale
        String time12Str = "04:23:45 PM";
        DateTimeFormatter time12Formatter = DateTimeFormatter.ofPattern("hh:mm:ss a", Locale.ENGLISH);
        LocalTime time12 = LocalTime.parse(time12Str, time12Formatter);
        System.out.println(time12); // Prints: 16:23:45

        // 4. Full Date + Time (24-hour format)
        String dateTimeStr = "11/02/2022 16:23:45";
        DateTimeFormatter dateTimeFullFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeStr, dateTimeFullFormatter);
        System.out.println(dateTime); // Prints: 2022-02-11T16:23:45

        // 5. Formatting a LocalDateTime back into a custom String
        System.out.println(dateTime.format(dateTimeFullFormatter)); // Prints: 11/02/2022 16:23:45

        // 6. ZonedDateTime parsing with offset (XXX) and Zone ID (VV)
        // Single quotes around '[' and ']' treat them as literal characters in the pattern
        String zonedStr = "11/02/2022 16:23:45 +05:30 [Asia/Kolkata]";
        DateTimeFormatter zonedFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss XXX '['VV']'", Locale.ENGLISH);
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(zonedStr, zonedFormatter);
        System.out.println(zonedDateTime); // Prints: 2022-02-11T16:23:45+05:30[Asia/Kolkata]

        // 7. Formatting a ZonedDateTime with a short zone name (z)
        DateTimeFormatter zonedDisplayFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a z", Locale.ENGLISH);
        System.out.println(zonedDateTime.format(zonedDisplayFormatter)); // Prints: 11/02/2022 04:23:45 PM IST
    }
}