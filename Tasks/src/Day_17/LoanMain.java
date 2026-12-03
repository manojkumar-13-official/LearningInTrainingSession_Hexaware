package Day_17;

import java.util.*;
import java.util.stream.Collectors;

public class LoanMain {

    public static void main(String[] args) {

        ArrayList<Loan> loans = new ArrayList<>();

        loans.add(new Loan(101, "Rahul", "Home", 2500000, 8.5, 20, "Delhi", "Approved"));
        loans.add(new Loan(102, "Amit", "Car", 800000, 9.5, 5, "Mumbai", "Approved"));
        loans.add(new Loan(103, "Priya", "Personal", 300000, 12, 3, "Delhi", "Pending"));
        loans.add(new Loan(104, "Neha", "Education", 500000, 7.5, 7, "Pune", "Approved"));
        loans.add(new Loan(105, "Karan", "Home", 3500000, 8, 25, "Mumbai", "Approved"));
        loans.add(new Loan(106, "Sneha", "Car", 600000, 10, 5, "Delhi", "Rejected"));
        loans.add(new Loan(107, "Arjun", "Personal", 200000, 13, 2, "Pune", "Approved"));
        loans.add(new Loan(108, "Pooja", "Education", 700000, 7, 8, "Delhi", "Pending"));
        loans.add(new Loan(109, "Rohan", "Home", 4000000, 8.2, 20, "Mumbai", "Approved"));
        loans.add(new Loan(110, "Anjali", "Car", 900000, 9, 6, "Pune", "Approved"));
        loans.add(new Loan(111, "Mohit", "Personal", 450000, 11, 4, "Delhi", "Approved"));
        loans.add(new Loan(112, "Simran", "Education", 550000, 7.2, 5, "Mumbai", "Rejected"));
        loans.add(new Loan(113, "Vikas", "Home", 3000000, 8.7, 15, "Pune", "Pending"));
        loans.add(new Loan(114, "Divya", "Car", 750000, 9.8, 5, "Delhi", "Approved"));
        loans.add(new Loan(115, "Aman", "Personal", 250000, 12.5, 3, "Mumbai", "Approved"));

        // Display all loans
        //1
        loans.stream().forEach(System.out::println);

        //2
        loans.stream().filter(l -> l.getLoanType().equals("Home")).forEach(l -> System.out.println(l.toString()));

        //3
        loans.stream().filter(l -> l.getAmount() > 500000).forEach(l -> System.out.println(l.toString()));

        //4
        loans.stream().filter(l -> l.getStatus().equals("Approved")).forEach(l -> System.out.println(l.toString()));

        //5
        loans.stream().filter(l->l.getInterestRate() < 9).forEach(l-> System.out.println(l.toString()));

        //6
        loans.stream().filter(l -> l.getLoanType().equals("Personal") && l.getCity().equals("Delhi")).forEach(l -> System.out.println(l.toString()));

        //7
        loans.stream().map(l->l.getCustomerName()).forEach(name-> System.out.println(name));

        //8
        loans.stream().map(l->l.getAmount()).forEach(amount-> System.out.println(amount));

        //9
        loans.stream().map(l->l.getCustomerName().toUpperCase()).forEach(name-> System.out.println(name));

        //10
        loans.stream().map(l->l.getAmount()+50000).forEach(amount-> System.out.println(amount));

        //11
        loans.stream().sorted(Comparator.comparing(l->l.getAmount())).forEach(l-> System.out.println(l));

        //12
        loans.stream().sorted(Comparator.comparing((Loan l)->l.getAmount()).reversed()).forEach(l-> System.out.println(l));

        //13
        loans.stream().sorted(Comparator.comparing((l)->l.getCustomerName())).forEach(l-> System.out.println(l));

        //14
        loans.stream().map(l->l.getLoanType()).distinct().forEach(l-> System.out.println(l));

        //15
        loans.stream().map(l->l.getCity()).distinct().forEach(l-> System.out.println(l));

        //16
        System.out.println("Aprroved Count : "+loans.stream().filter(l -> l.getStatus().equals("Approved")).count());

        //17
        System.out.println("Minimum Loan Amount : "+loans.stream().mapToDouble(l -> l.getAmount()).min().orElse(0.0));

        //18
        System.out.println("Minimum Loan Amount : "+loans.stream().mapToDouble(l->l.getAmount()).max().orElse(0.0));

        //19
        double interest = loans.stream().mapToDouble(l -> l.getInterestRate()).max().orElse(0.0);
        loans.stream().filter(l->l.getInterestRate()==interest).forEach(l-> System.out.println(l.getCustomerName()));


        //20
        double duration = loans.stream().mapToDouble(l -> l.getDuration()).max().orElse(0.0);
        loans.stream().filter(l->l.getDuration()==duration).forEach(l-> System.out.println(l.toString()));

        //21
        double totalAmount = loans.stream().map(l->l.getAmount()).reduce(0.0,(a,b)->a+b);
        System.out.println("Total LoanAmount : "+totalAmount);

        //22
        List<Loan> approvedList = loans.stream().filter(l->l.getStatus().equals("Approved")).collect(Collectors.toList());
        System.out.println("Loan Approved List : ");
        approvedList.stream().forEach(l-> System.out.println(l));

        //23
        Map<String,Long> loanCategory = loans.stream().collect(Collectors.groupingBy(l->l.getLoanType(),Collectors.counting()));
        System.out.println(loanCategory);

        //24
        Map<String,Double> loanCity = loans.stream().collect(Collectors.groupingBy(l->l.getCity(),Collectors.summingDouble(l->l.getAmount())));
        System.out.println(loanCity);

        //25
//        Map<String,Double> maxLoanInType = loans.stream().collect(Collectors.groupingBy(l->l.getLoanType(),Collectors.maxBy(Comparator.comparing(l->l.getAmount()))));
//        System.out.println(maxLoanInType);
    }
}