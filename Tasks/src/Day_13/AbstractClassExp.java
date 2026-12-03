package Day_13;

public class AbstractClassExp {
    public static void main(String[] args) {
       Gemini gem = new Gemini();
       gem.generate();
    }
}
abstract class LLM{
    abstract void generate();
}
class Gemini extends LLM{
    void generate(){
        System.out.println("This helps to solve the problem");
    }
}