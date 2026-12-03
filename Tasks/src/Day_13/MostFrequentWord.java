package Day_13;

import java.util.HashMap;
import java.util.Map;

public class MostFrequentWord {
    public static void main(String[] args) {
        String s = "Java is easy and Java is powerful";
        String[] arr = s.split("\\s+");
        Map<String,Integer> map = new HashMap<>();
        int max = Integer.MIN_VALUE;
        for(String word:arr){
            int freq = map.get(word)==null?0:map.get(word);
            map.put(word,freq+1);
            max = Math.max(max,freq+1);
        }
        System.out.println("Maximum Frequent Word : ");
        for(String key:map.keySet()){
            if(map.get(key)==max){
                System.out.println(key+" = "+max);
            }
        }
    }
}
