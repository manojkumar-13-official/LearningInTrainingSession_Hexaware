package Day_16;
@FunctionalInterface
interface Payment{
    void pay(double amount);
    static void paymentInfo(){
        System.out.println("Welcome to Online Payment System");
    }
    default void receipt(){
        System.out.println("Payment receipt generated successfully");
    }
}
public class PaymentSystem {
    public static void main(String[] args) {
        Payment.paymentInfo();
//        Payment p = (amount)-> {
//            if(amount==5000){
//                System.out.println("Credit Card Payment : "+amount);
//            }else if(amount==2000){
//                System.out.println("UPI Payment : "+amount);
//            }else if(amount==10000){
//                System.out.println("Net Banking Payment : "+amount);
//            }
//        };
//        p.pay(5000);
//        p.receipt();
//        p.pay(2000);
//        p.receipt();
//        p.pay(10000);
//        p.receipt();
        Payment cc = (amount)-> {
            if (amount == 5000) {
                System.out.println("Credit Card Payment : " + amount);
            }
        };
        cc.pay(5000);
        cc.receipt();
        Payment upi = (amount)-> {
            if (amount == 2000) {
                System.out.println("UPI Payment : " + amount);
            }
        };
        upi.pay(2000);
        upi.receipt();
        Payment net = (amount)-> {
            if (amount == 10000) {
                System.out.println("Net Banking Payment : " + amount);
            }
        };
        net.pay(10000);
        net.receipt();
    }
}
