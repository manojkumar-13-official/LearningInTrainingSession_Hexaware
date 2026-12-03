package Day_12;

import java.util.Scanner;

public class MonthlyPay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt(), result = 0;
//            if(n<=100){
//                result = n*5;
//            }else if(n<=200){
//                result = (100*5)+(n-100)*4;
//            }else if(n<=300){
//                result = (100*5)+(100*4)+(n-200)*3;
//            }else if(n<=400){
//                result = (100*5)+(100*4)+(100*3)+(n-300)*2;
//            }else{
//                result = (100*5)+(100*4)+(100*3)+(100*2)+(n-400);
//            }
//        System.out.println(result);
        //printTable(5);
    }
    public static void printTable(int n){
        for(int i=1;i<=10;i++){
            System.out.println(n*i);
        }
    }

}
