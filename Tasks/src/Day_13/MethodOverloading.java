package Day_13;

public class MethodOverloading {
    public static void main(String[] args) {
        Add add = new Add();
        add.addElement(10,20);
        add.addElement("MANOJ","KUMAR");
    }
}
class Add{
    void addElement(int a,int b){
        System.out.println(a+b);
    }
    void addElement(String a,String b){
        System.out.println(a+b);
    }
}