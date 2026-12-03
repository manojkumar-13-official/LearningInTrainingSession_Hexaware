package Day_13;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String s = "programming";
        StringBuilder sb = new StringBuilder();
        Set<Character> set = new HashSet<>();
        for(char ch:s.toCharArray()){
            if(!set.contains(ch)){
                sb.append(ch);
                set.add(ch);
            }
        }
        System.out.println("Duplicate Removed : "+sb.toString());
    }
}
