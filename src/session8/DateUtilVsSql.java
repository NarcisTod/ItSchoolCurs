package session8;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;

public class DateUtilVsSql {

    static void main() {

        Date utildate = new Date();
        System.out.println(utildate);

        java.sql.Date sqlDate = new java.sql.Date(utildate.getTime());
        System.out.println(sqlDate);

        Timestamp timestamp = Timestamp.from(Instant.now());
        System.out.println(timestamp);

        Timestamp today = new Timestamp(utildate.getTime());
        System.out.println(today);

    }
}
