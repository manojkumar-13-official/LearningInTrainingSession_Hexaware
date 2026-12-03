package Day_17;

import java.util.function.BinaryOperator;

public class BillCalculator {
    public static void main(String[] args) {
        BinaryOperator<Double> highestBillAmount = (amount1,amount2) -> Math.max(amount1,amount2);
        System.out.println("Highest Bill Amount : "+highestBillAmount.apply(21572.00,22500.00));
    }
}
