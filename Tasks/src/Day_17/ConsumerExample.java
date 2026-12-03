package Day_17;

import java.util.function.Consumer;

public class ConsumerExample {
    public static void main(String[] args) {
        Consumer<String> con1 = name -> System.out.println(name+" : Big Billion Days start");
        Consumer<String> con2 = name -> System.out.println(name+" : Big Billion Days End");
        con1.andThen(con2).accept("Amazon");

        Consumer<Double> emp1 = salary -> System.out.println("Employee Bonus : "+salary*0.05);
        Consumer<Double> emp2 = salary -> System.out.println("Employee Total Salary : "+(salary+(salary*0.05)));
        emp1.andThen(emp2).accept(54000.00);
    }
}
