package Day_20.code;

public class Clock extends Thread{

    public void run() {
        for (int i = 1; i <=10 ; i++) {
            System.out.println(" Clock : "+i);
            try{
                Thread.sleep(1000);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
