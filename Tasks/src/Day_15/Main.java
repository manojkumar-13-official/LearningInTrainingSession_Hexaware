package Day_15;

public class Main
{
    public static void main(String[] args)
    {
        // Create Student objects
        // Display Student details using toString()
        Student st = new Student(122,"MANOJ","Java",199.99);
        System.out.println(st.toString());

        // Create Product objects
        // Compare products using equals()
        Product prod = new Product(101,"SmartPhone",27999.00);
        System.out.println(prod.equals(new Product(101,"SmartPhone",27999.00)));

        // Create Employee objects
        // Display hashCode()
        Employee emp = new Employee(2122,"MANO","Development");
        System.out.println(emp.hashCode());

        // Create Customer objects
        // Compare customers using equals()
        // Display hashCode()
        Customer cus = new Customer(102122,"MANOJ","Chennai");
        System.out.println(cus.equals(new Customer(102122,"MANO","Chennai")));
        System.out.println(cus.hashCode());

        // Create Movie objects
        // Display movie details
        // Compare movies
        // Display hashCode()
        Movie movie = new Movie(1712,"Doomsday","Action",299.99);
        System.out.println(movie.toString());
        System.out.println(movie.equals(new Movie(1712,"Doomsday","Action",250.00)));
        System.out.println(movie.hashCode());
    }
}

