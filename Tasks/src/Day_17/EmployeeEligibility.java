package Day_17;

import java.util.function.Predicate;

public class EmployeeEligibility {
    public static void main(String[] args) {
        Predicate<Integer> p1 = (age) -> age>25;
        Predicate<Integer> p2 = (experience) -> experience>3;
        System.out.println(p1.and(p2).test(27));
    }
}
