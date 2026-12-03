package Day_13;

import java.util.HashMap;

public class FrequencyOfNumber {
    public static void main(String[] args) {
        int[] arr = {2,3,2,5,3,2,8};
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int val:arr){
            map.put(val,map.getOrDefault(val,0)+1);
        }
        for(int val: map.keySet()){
            System.out.println(val+" = "+map.get(val));
        }
    }
}
