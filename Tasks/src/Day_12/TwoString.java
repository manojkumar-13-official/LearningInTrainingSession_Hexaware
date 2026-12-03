package Day_12;

import java.util.Scanner;

public class TwoString {
//    public static void main(String[] args) {
//        String s1 = "MANOJ";
//        String s2 = "MANOJ";
//        System.out.println((s1==s2)?"SAME":"NOT SAME");
//    }

//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String userName = sc.nextLine(), password = sc.nextLine();
//        if(userName.equalsIgnoreCase("ADMIN") && password.equals("admin123")){
//            System.out.println("Valid User");
//        }else{
//            System.out.println("Invalid User");
//        }
//    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(!(age<0) && age>=18){
            System.out.println("Eligible for Voting");
        }else{
            System.out.println("Not Eligible for Voting");
        }
    }
}
