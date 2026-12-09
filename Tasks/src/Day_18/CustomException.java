package Day_18;

import java.util.Arrays;
import java.util.List;

public class CustomException {
    public static void main(String[] args) {
            List<String> menuItem = Arrays.asList("Pizza","Burger","French Fries","Crispy Chicken");
        String orderedItem = "Pasta";
        try{
            if(!menuItem.contains(orderedItem)){
                throw new InvalidMenuItemException("Item not in the restaurant");
            }
            System.out.println();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
