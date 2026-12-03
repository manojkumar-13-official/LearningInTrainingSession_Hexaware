package Day_15;

@FunctionalInterface
interface SocialMedia{
    void notification();
    default void internetStatus(){
        System.out.println("Internet Required to access the application");
    }
}
class Instagram implements SocialMedia{
    public void notification(){
        System.out.println("Updates in Instagram");
    }
}
class Facebook implements SocialMedia{
    public void notification(){
        System.out.println("Updates in Facebook");
    }
}
public class SocialMediaExample {
    public static void main(String[] args) {
        Instagram instagram = new Instagram();
        instagram.notification();
        instagram.internetStatus();
    }
}
