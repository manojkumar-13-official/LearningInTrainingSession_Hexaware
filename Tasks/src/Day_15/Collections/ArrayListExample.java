package Day_15.Collections;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        List<Integer> l1 = new ArrayList();

        l1.add(1);
        l1.add(-2);
        l1.add(20);
        l1.add(50);
        l1.add(-90);
        l1.add(-2);
        l1.add(20);
        List<Integer> posList = new ArrayList<>();
        List<Integer> negList = new ArrayList<>();
        for(int val:l1){
            if(val > 0){
                posList.add(val);
            }else{
                negList.add(val);
            }
        }

        System.out.println("Positive List : "+posList);
        System.out.println("Negative List : "+negList);
    }
}
