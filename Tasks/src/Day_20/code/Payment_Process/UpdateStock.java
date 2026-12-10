package Day_20.code.Payment_Process;

public class UpdateStock extends Thread{
    public void run() {
        System.out.println("Updating stock");
        System.out.println("Stock updated");

        Confirmation t3 = new Confirmation();
        t3.start();
    }
}
