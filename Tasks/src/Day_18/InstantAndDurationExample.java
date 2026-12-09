package Day_18;

import java.time.Instant;

public class InstantAndDurationExample {
    public static void main(String[] args) {
        Instant current = Instant.now();
        System.out.println("Current Instant: " + current);

        Instant date = Instant.parse("2026-12-04T13:14:16Z");
        System.out.println("Parsed Instant: " + date);

        System.out.println("Epoch Seconds: " + date.getEpochSecond());

        System.out.println("Epoch Milliseconds: " + date.toEpochMilli());

        System.out.println("After 60 Seconds: " + date.plusSeconds(60));

        System.out.println("Before 30 Seconds: " + date.minusSeconds(30));

        System.out.println("Is Before Current? " + date.isBefore(current));

        System.out.println("Is After Current? " + date.isAfter(current));
    }
}
