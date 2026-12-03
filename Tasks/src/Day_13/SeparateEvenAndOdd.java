package Day_13;

public class SeparateEvenAndOdd {
    public static void main(String[] args) {
        int[] arr = {11,20,15,8,7,12,9};
        int n = arr.length;
        int[] tempArr = new int[n];
        int st = 0, end = n-1;
        for(int val:arr){
            if(val%2==0){
                tempArr[st++] = val;
            }else{
                tempArr[end--] = val;
            }
        }
        System.out.println("Separated Result : ");
        for(int res:tempArr){
            System.out.print(res+" ");
        }
    }
}
