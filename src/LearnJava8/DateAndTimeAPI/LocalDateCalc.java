package LearnJava8.DateAndTimeAPI;

import java.time.LocalDate;
import java.time.Month;

public class LocalDateCalc {
    public static void main(String[] args) {
        LocalDate now = LocalDate.now();
        System.out.println(now);

        int dayOfMonth = now.getDayOfMonth();
        int month = now.getMonthValue();
        int year = now.getYear();
        System.out.println(dayOfMonth);
        System.out.println(month);
        System.out.println(year);

        LocalDate yesterday = now.minusDays(10);
        System.out.println(yesterday);

        LocalDate lastMonth = now.minusMonths(1);
        System.out.println(lastMonth);

        if(now.isAfter(lastMonth)){
            System.out.println("Yes Bro!");
        }
    }
}
