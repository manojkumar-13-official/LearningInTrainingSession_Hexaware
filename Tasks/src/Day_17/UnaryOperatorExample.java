package Day_17;

import java.util.function.UnaryOperator;

public class UnaryOperatorExample {
    public static void main(String[] args) {
        UnaryOperator<Integer> uop = (num)-> num*num;
        System.out.println(uop.apply(10));
    }
}
