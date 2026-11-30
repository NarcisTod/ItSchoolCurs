package session8;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeClass {

    static void main() {

        LocalDateTime today = LocalDateTime.now();
        System.out.println(today);
        LocalDateTime yesterday = LocalDateTime.now().minusDays(1);
        LocalDateTime tomorrow = LocalDateTime.now().plusDays(1);

        System.out.println(today.isAfter(yesterday));
        System.out.println(today.isBefore(tomorrow));
        System.out.println(today.toLocalDate());

        LocalDateTime day = LocalDateTime.of(1999,12,9,12,59);
        System.out.println(day);
        System.out.println(day.getYear());
        System.out.println(day.getMonth());
        System.out.println(day.getMonthValue());
        System.out.println(day.getDayOfYear());
        System.out.println(day.getDayOfMonth());
        System.out.println(day.getDayOfWeek());
        System.out.println(day.getHour());
        System.out.println(day.getMinute());

    }
}



