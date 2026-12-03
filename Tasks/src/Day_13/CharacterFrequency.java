package Day_13;

public class CharacterFrequency {
    public static void main(String[] args) {
        char[]  arr= "programming".toCharArray();
        char[] vis = new char[256];
        for(int i = 0;i<arr.length-1;i++){
            int count = 1;
            if(arr[i] == '0') continue;
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    count++;
                    arr[j] = '0';
                }
            }
            System.out.println(arr[i]+" = "+count);
        }
    }
}
