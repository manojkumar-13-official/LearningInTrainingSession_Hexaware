package Day_13;

import java.util.Arrays;

public class MergeTwoArrays {
    public static void main(String[] args) {
        int[] arr1 = {5,2,8};
        int[] arr2 = {1,9,3};
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        int n = arr1.length,l =0,r =0,k = 0, m = arr2.length;
        int[] arr = new int[n+m];
        while(l < n && r < m){
            if(arr1[l] < arr2[r]){
                arr[k++] = arr1[l++];
            }else{
                arr[k++] = arr2[r++];
            }
        }
        while(l < n){
            arr[k++] = arr1[l++];
        }
        while(r < m){
            arr[k++] = arr2[r++];
        }
        System.out.println("Merged Array : "+ Arrays.toString(arr));
    }
}
