package Day_17;

import java.util.function.BiFunction;

public class ShoppingCart {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> totalPrice = (price,quantity) -> price*quantity;
        System.out.println("Total Amount : "+totalPrice.apply(500,4));
    }
}
