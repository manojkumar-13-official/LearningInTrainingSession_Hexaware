package Day_12;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(sumOfDigits(n));
        System.out.println(reverseOfDigits(n));
        System.out.println(isPalindrome(n)?"Number is Palindrome":"Number is Not Palindrome");
    }
    public static int sumOfDigits(int n){
        int result = 0;
        while(n > 0){
            result+=(n%10);
            n/=10;
        }
        return result;
    }
    public static int reverseOfDigits(int n){
        int result = 0;
        while(n > 0){
            result=(result*10)+(n%10);
            n/=10;
        }
        return result;
    }
    public static boolean isPalindrome(int n){
        if(n == reverseOfDigits(n)){
            return true;
        }
        return false;
    }
}
