package Day_13;

public class PairSum {
    public static void main(String[] args) {
        int[] arr = {2,4,3,5,7,8,1};
        int target = 9, n = arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]+arr[j] == target){
                    System.out.println(arr[i]+" -- "+arr[j]);
                }
            }
        }
    }
}
