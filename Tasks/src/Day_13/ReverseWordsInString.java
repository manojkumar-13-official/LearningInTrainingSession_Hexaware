package Day_13;

public class ReverseWordsInString {
    public static void main(String[] args) {
        String s = "Java is a programming language";
        String[] arr = s.split("\\s+");
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
}
