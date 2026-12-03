package Day_13;

import java.util.HashSet;
import java.util.Set;

public class FindCommonElements {
    public static void main(String[] args) {
        int[] arr1 = {10,20,30,40,50}, arr2 = {30,40,50,60,70};
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        System.out.println("Common Elements are : ");
        for(int val:arr2){
            if(set.contains(val)){
                System.out.print(val+" ");
            }
        }
    }
}
