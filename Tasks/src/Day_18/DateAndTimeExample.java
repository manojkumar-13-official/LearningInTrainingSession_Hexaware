package Day_18;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class DateAndTimeExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // LocalDate
        LocalDate localDate = LocalDate.now();
        System.out.println("Current Date : "+localDate);
        System.out.println("Current Month : "+localDate.getMonth());
        System.out.println("Current year : "+localDate.getYear());
        System.out.println("Add five days : "+localDate.plusDays(5));
        System.out.println("Add months : "+localDate.plusMonths(2));
        System.out.println("Current Date based on UTC : "+localDate.now(Clock.systemUTC()));

        //LocalDateTime
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println("Date with time : "+localDateTime);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDate = localDateTime.format(formatter);

        System.out.println("Original DateTime: " + localDateTime);
        System.out.println("New DateTime: " + formattedDate);



    }
}
