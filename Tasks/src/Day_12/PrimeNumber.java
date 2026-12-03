package Day_12;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(isPrime(n)?"Prime Number":"Not a Prime Number");
        countNumberOfPrime(100,200);
        printFirstTenPrimeNumbers();
    }

    private static void printFirstTenPrimeNumbers() {
        int count = 0;
        int st = 2;
        while(count < 10){
            int f = 1;
            for(int i=2;i<=Math.sqrt(st);i++){
                if(st%i==0){
                    f = 0;
                    break;
                }
            }
            if(f==1){
                System.out.print(st+" ");
                count++;
            }
            st++;
        }
    }

    private static void countNumberOfPrime(int st, int end) {
        int count = 0;
        for(int i=st;i<=end;i++){
            if(isPrime(i)){
                count+=1;
            }
        }
        System.out.println(count);
    }

    private static boolean isPrime(int n) {
        if(n<=1) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
}
