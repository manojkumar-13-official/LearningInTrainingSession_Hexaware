package Day_12;

import java.util.Scanner;

public class LoneStatus {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String gender = sc.next();
//        int age = sc.nextInt();
//        int workExp = sc.nextInt();
//        if((gender.equalsIgnoreCase("male") && age>25 && workExp>5)
//        ||(gender.equalsIgnoreCase("female") && age>21 && workExp>4)){
//            System.out.println("Loan Approved");
//        }else{
//            System.out.println("Loan Not Approved");
//        }
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        System.out.println((n>0)?"Positive":"Negative");
//        System.out.println(10/3);
        int x = 1;
        System.out.println(x++ + ++x * 2);
        int x1 = 4;
        System.out.println(-x1++ + ++x1);
        int a = 8;
        System.out.println(a>>1+1);
    }
}
