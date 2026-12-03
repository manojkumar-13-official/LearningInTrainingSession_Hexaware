package Day_16;

import java.util.function.Function;

public class FunctionInterfaceExample {
    public static void main(String[] args) {
//        Function<Double,Double> bonus = salary -> (salary+(salary*0.05));
//        System.out.println(bonus.apply(37000.00));

        Function<Integer,Integer> f1 = n->n*n;
        Function<Integer,Integer> f2 = n-> n+n;
        System.out.println("AndThen : "+f1.andThen(f2).apply(5));
        System.out.println("Compose : "+f1.compose(f2).apply(5));
    }
}
