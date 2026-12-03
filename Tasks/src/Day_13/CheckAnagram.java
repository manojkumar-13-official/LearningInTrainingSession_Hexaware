package Day_13;

import java.util.Arrays;

public class CheckAnagram {
    public static void main(String[] args) {
        String s1 = "triangle", s2 = "integral";
        if(s1.length()!=s2.length()){
            System.out.println("Not Anagram");
            return;
        }
        char arr1[] = s1.toCharArray();
        char arr2[] = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(Arrays.equals(arr1,arr2)){
            System.out.println("Anagram");
        }else{
            System.out.println("Not Anagram");
        }



    }
}
