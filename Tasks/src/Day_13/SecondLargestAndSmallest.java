package Day_13;

import java.util.Scanner;

public class SecondLargestAndSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        secondLargestAndSmallest(sc);
    }

    private static void secondLargestAndSmallest(Scanner sc) {
        int[] arr = {10,5,20,8,15,2};
        int large = arr[0],secLarge = Integer.MIN_VALUE, small = arr[0], secSmall = Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            if(arr[i] > large){
                secLarge = large;
                large = arr[i];
            }else if(arr[i]<large && arr[i] > secLarge){
                secLarge = arr[i];
            }

            if(arr[i] < small){
                secSmall = small;
                small = arr[i];
            }else if(arr[i] > small && arr[i] < secSmall){
                secSmall = arr[i];
            }
        }
        System.out.println("Second largest : "+secLarge+"\nSecond Smallest : "+secSmall);
    }
}
