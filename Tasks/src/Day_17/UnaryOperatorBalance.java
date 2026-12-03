package Day_17;

import java.util.function.UnaryOperator;

public class UnaryOperatorBalance {
    public static void main(String[] args) {
        UnaryOperator<Double> newBalance = (balance) -> balance + (balance*0.05);
        System.out.println("New Balance = "+newBalance.apply(10000.00));
    }
}
