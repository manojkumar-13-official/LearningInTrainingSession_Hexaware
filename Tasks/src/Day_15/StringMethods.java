package Day_15;

public class StringMethods {
    public static void main(String[] args) {
        String s = "Hello Welcome";

        System.out.println(s.length());
        System.out.println(s.toUpperCase());
        System.out.println(s.toLowerCase());
        System.out.println(s.charAt(6));
        System.out.println(s.substring(0,5));
        System.out.println(s.contains("Welcome"));
    }
}
