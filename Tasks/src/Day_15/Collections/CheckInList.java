package Day_15.Collections;

import java.util.*;

public class CheckInList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> names = new ArrayList<>();
        names.add("Manoj");
        names.add("Kumar");
        String name = sc.nextLine();
        if(names.contains(name)){
            System.out.println("The New Name was already present");
        }else{
            names.add(name);
            System.out.println("The New Name added in the list");
        }
    }
}
