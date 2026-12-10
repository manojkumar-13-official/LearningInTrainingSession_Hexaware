package Day_20.code.Payment_Process;

public class Payment extends Thread{
    public void run() {
        System.out.println("Processing payment");
        System.out.println("Payment confirmed");

        UpdateStock t2 = new UpdateStock();
        t2.start();
    }
}
