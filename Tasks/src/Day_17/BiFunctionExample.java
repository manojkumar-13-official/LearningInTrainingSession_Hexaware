package Day_17;

import java.util.function.BiFunction;

public class BiFunctionExample {

    public static void main(String[] args) {
        BiFunction<Double, Double,Double> amountPaid = (beforeDiscount,discount) -> beforeDiscount - (beforeDiscount * discount);
        System.out.println(amountPaid.apply(22000.00,0.10));
    }
}
