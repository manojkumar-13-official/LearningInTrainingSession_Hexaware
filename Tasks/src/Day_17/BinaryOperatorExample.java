package Day_17;

import java.util.function.BinaryOperator;

public class BinaryOperatorExample {
    public static void main(String[] args) {
        BinaryOperator<Integer> minValue = (totalDistance, distanceCovered) -> totalDistance - distanceCovered;
        System.out.println("Remaining Distance : "+minValue.apply(1000,567));
    }
}
