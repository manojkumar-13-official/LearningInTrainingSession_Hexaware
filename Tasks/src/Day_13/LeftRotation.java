package Day_13;

public class LeftRotation {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50};
        int k = 2;
        rotate(arr,k);

        for(int val:arr){
            System.out.println(val+" ");
        }
    }

    static void reverse(int[] arr, int start, int end) {
        if (start >= end) {
            return;
        }

        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        reverse(arr, start + 1, end - 1);
    }

    static void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }
}
