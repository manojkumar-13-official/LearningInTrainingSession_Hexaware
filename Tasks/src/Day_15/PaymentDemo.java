package Day_15;

import java.util.Scanner;

interface Payment
{
    void pay(double amount);
    void displayPaymentDetails();
}

class CreditCardPayment implements Payment
{
    double amount;
    double charges;
    double totalAmount;

    public void pay(double amount)
    {
        this.amount = amount;
        this.charges = 0;
        this.totalAmount = amount + charges;
    }

    public void displayPaymentDetails()
    {
        System.out.println("Total Charges for payment : "+totalAmount);
    }
}

class UPIPayment implements Payment
{
    double amount;
    double charges;
    double totalAmount;

    public void pay(double amount)
    {
        this.amount = amount;
        this.charges = amount * 0.01;
        this.totalAmount = amount + charges;
    }

    public void displayPaymentDetails()
    {
        System.out.println("Total Charges for payment : "+totalAmount);
    }
}

class NetBankingPayment implements Payment
{
    double amount;
    double charges;
    double totalAmount;

    public void pay(double amount)
    {
        this.amount = amount;
        this.charges = amount * 0.02;
        this.totalAmount = amount + charges;
    }

    public void displayPaymentDetails()
    {
        System.out.println("Total Charges for payment : "+totalAmount);
    }
}

public class PaymentDemo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Payment p = null;

        System.out.println("===== PAYMENT MENU =====");
        System.out.println("1. Credit Card Payment");
        System.out.println("2. UPI Payment");
        System.out.println("3. Net Banking Payment");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        switch(choice)
        {
            case 1:
                p = new CreditCardPayment();
                p.pay(amount);
                p.displayPaymentDetails();
                break;

            case 2:
                p = new UPIPayment();
                p.pay(amount);
                p.displayPaymentDetails();
                break;

            case 3:
                p = new NetBankingPayment();
                p.pay(amount);
                p.displayPaymentDetails();
                break;

            default:
                System.out.println("Invalid Choice");
                break;
        }
        sc.close();
    }
}