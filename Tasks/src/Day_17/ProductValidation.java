package Day_17;

import java.util.function.Predicate;

public class ProductValidation {
    public static void main(String[] args) {
        Predicate<Integer> p1 = (price) -> price>=500;
        Predicate<Integer> p2 = (price) -> price<=5000;
        System.out.println("And() : "+p1.and(p2).test(200));
        System.out.println("Or() : "+p1.or(p2).test(2000));
        System.out.println("Negate() : "+p1.negate().test(100));
    }
}
