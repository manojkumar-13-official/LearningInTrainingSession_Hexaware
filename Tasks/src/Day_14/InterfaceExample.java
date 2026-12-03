package Day_14;
interface Person{
    void showDetails();
}
class Student implements Person{
    int rollNo;
    String name;

    public Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    public void showDetails(){
        System.out.println("RollNo : "+rollNo+" Name : "+name);
    }
}
public class InterfaceExample {
    public static void main(String[] args) {
        Person p = new Student(122,"MANO");
        p.showDetails();
        System.gc();
    }
}
