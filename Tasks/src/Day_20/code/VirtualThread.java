package Day_20.code;

public class VirtualThread {
    public static void main(String[] args) throws Exception {

        for (int i = 1; i <= 10; i++) {
            int customerId = i;
            Thread.ofVirtual().start(() -> {
                System.out.println("Customer " + customerId +" checking balance...");
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Customer " + customerId + " balance is Rs. 5000");
            });
        }
        Thread.sleep(3000);
    }
}
