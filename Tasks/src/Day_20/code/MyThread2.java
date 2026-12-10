package Day_20.code;

public class MyThread2 extends Thread{

    public void run(){
        for (int i = 1; i <= 10 ; i++) {
            System.out.println(" Thread 2 : "+i);
        }
    }
}
