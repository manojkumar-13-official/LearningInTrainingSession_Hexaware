package Day_17;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductMain {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", 55000, 10, "Delhi"));
        products.add(new Product(102, "Mouse", 500, 50, "Mumbai"));
        products.add(new Product(103, "Keyboard", 1200, 30, "Pune"));
        products.add(new Product(104, "Monitor", 12000, 15, "Delhi"));
        products.add(new Product(105, "Printer", 8500, 8, "Chennai"));
        products.add(new Product(106, "Mobile", 25000, 20, "Mumbai"));
        products.add(new Product(107, "Tablet", 18000, 12, "Pune"));
        products.add(new Product(108, "Headphones", 2000, 40, "Delhi"));
        products.add(new Product(109, "Speaker", 3500, 25, "Chennai"));
        products.add(new Product(110, "Webcam", 1500, 18, "Mumbai"));

//        // Display all products
////        for (Product p : products) {
////            System.out.println(p.toString());
////        }
//
//        products.stream().filter((p)->p.getPrice()>=20000).map((p)-> p.getName() + (p.getPrice()*10/100))
//                .forEach((p)-> System.out.println(p.toString()));

        //products.stream().filter(p->p.getCity().equals("Mumbai") || p.getCity().equals("Delhi")).map(p->p.getPrice()*0.05).forEach(p-> System.out.println(p.toString()));
//        List<Product> list = products.stream().filter(p->p.getQty() > 20).collect(Collectors.toList());
//        list.forEach(p-> System.out.println(p.toString()));
//
//        List<String> productName = products.stream().filter(p->p.getCity().equals("Delhi") || p.getCity().equals("Chennai")).map(p->p.getName()).collect(Collectors.toList());
//        productName.forEach(p-> System.out.println(p.toString()));
//        //products.stream().forEach(p-> System.out.println(p.getPid()+"----"+p.getName()));
//        System.out.println("Filter By Id: ");
//        products.stream().filter(p->p.getPid()==4).forEach(p-> System.out.println(p.toString()));
//        System.out.println("Filter By Price: ");
//        products.stream().filter(p->p.getPrice() >=20000 && p.getPrice()<=30000).forEach(p-> System.out.println(p.getName()));
//        System.out.println("Filter By City: ");
//        products.stream().filter(p->p.getCity().equals("Delhi")).forEach(p-> System.out.println(p.toString()));
//
//        System.out.println("Listout the Printer Price: ");
//        products.stream().filter(p->p.getName().equals("Printer")).forEach(p-> System.out.println(p.getPrice()));
//
//        List<Integer> list = Arrays.asList(10,13,15,14,27,32,40);
//        Stream<Integer> str = list.stream().filter(n->n%2==0);
//        str.forEach(n-> System.out.print(n+" "));

//        List<Integer> sales = Arrays.asList(20000,3000,40000,60000,70000,-4000,-100);
//        System.out.println("Filter by >= 20000");
//        sales.stream().filter(n->n>=20000).forEach(num-> System.out.print(num+" "));
//        System.out.println("\nFilter divide by 5");
//        sales.stream().filter(n->n%5==0).forEach(num-> System.out.print(num+" "));
//        System.out.println("\nFilter by <>= 20000");
//        sales.stream().filter(n->n!=20000).forEach(num-> System.out.print(num+" "));
//        System.out.println("\nFilter by >= 10000 and <=30000");
//        sales.stream().filter(n->n>=10000 && n<=30000).forEach(num-> System.out.print(num+" "));
//
//        System.out.print("\nOld Price : ");
//        sales.forEach(price-> System.out.print(price+" "));
//        System.out.print("\nNew Price : ");
//        sales.stream().map(price -> price+200).forEach(price-> System.out.print(price+" "));

        products.stream().sorted(Comparator.comparing(p->p.getCity())).forEach(p-> System.out.println(p.toString()));
        products.stream().map(p->p.getCity()).distinct().forEach(p-> System.out.println(p.toString()));

        int count = (int) products.stream().filter(p->p.getCity().equals("Chennai")).count();
        System.out.println("Count products in chennai : "+count);

        products.stream().filter(p->p.getCity().equals("Mumbai")).limit(2).forEach(p-> System.out.println(p.toString()));

        System.out.println("Perform Based on product name");
        Map<String,Double> map = products.stream().collect(Collectors.groupingBy((p)->p.getName(),Collectors.summingDouble((p)->p.getPrice())));
        System.out.println(map);


    }
}
