package Day_15;

public class StringExample {
    public static void main(String[] args) {

        String s1 = "Java";
        String s2 = "Java";
        System.out.println((s1==s2)?"Matched":"Not Matched");
        System.out.println((s1.equals(s2))?"Matched":"Not Matched");


        String str1 = new String("Welcome Java");
        String str2 = new String("Welcome Java");

        System.out.println((str1==str2)?"Matched":"Not Matched");
        System.out.println((str1.equals(str2))?"Matched":"Not Matched");
    }
}
