package Day_13;

import java.util.Arrays;

public class MoveNegativeNumbers {
    public static void main(String[] args) {
        int[] arr = {10,-5,20,-8,15,-2};
        int st = 0, end = arr.length-1;
        while(st < end){
            if(arr[st] < 0){
                st++;
            }else if(arr[end]>=0){
                end--;
            }else{
                int temp = arr[st];
                arr[st] = arr[end];
                arr[end] = temp;
                st++;
                end--;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
