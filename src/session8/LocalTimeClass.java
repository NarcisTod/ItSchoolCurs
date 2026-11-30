package session8;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LocalTimeClass {

    static void main() {

        LocalDate today = LocalDate.now();
        System.out.println(today);

        today = today.plusDays(10);
        System.out.println(today);

        today = today.minusMonths(2);
        System.out.println(today);

        System.out.println(today.getDayOfWeek());

        String day = "19-12-2025";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(day, formatter);
        System.out.println(date);


    }
}
