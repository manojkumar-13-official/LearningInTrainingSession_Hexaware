package Day_16;

import java.util.function.Function;
import java.util.function.Predicate;

public class PredicateExample {
    public static void main(String[] args) {

        Predicate<Integer> p1 = (num) -> num%2==0;

        Predicate<Integer> p2 = (num) -> num > 0;

        Predicate<Integer> p3 = p1.and(p2);
        System.out.println(p3.test(20));
        System.out.println(p3.negate().test(-10));

    }
}
