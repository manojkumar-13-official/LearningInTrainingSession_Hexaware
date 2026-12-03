package Day_17;

import java.time.LocalDate;
import java.util.function.Supplier;

public class SupplierExample {
    public static void main(String[] args) {
        Supplier<LocalDate> currentDate = () -> LocalDate.now();

        System.out.println("Current Date : "+currentDate.get());

        Supplier<Double> piValue = () -> Math.PI;
        System.out.println("The Value of PI : "+piValue.get());
    }
}
