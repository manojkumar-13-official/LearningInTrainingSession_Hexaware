package Day_17;

import java.util.function.BiPredicate;

public class BiPredicateExample {
    public static void main(String[] args) {
        BiPredicate<Double,Boolean> discount = (price,premiumMember) -> price>=2000 && premiumMember;

        if(discount.test(2500.00,true)){
            System.out.println("Customer Eligible for discount");
        }else{
            System.out.println("Customer Not Eligible for discount");
        }
    }
}
