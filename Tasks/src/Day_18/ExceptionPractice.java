package Day_18;

public class ExceptionPractice {
    public static void main(String[] args) {
        String s = null;
        try{
            System.out.println(s.charAt(0));
            int a = 20;
            System.out.println(a/0);
        }catch (NullPointerException e){
            throw new NullPointerException("No Content in the given string");
        }catch (ArithmeticException e){
            System.out.println(e.getMessage());
        }
    }
}
