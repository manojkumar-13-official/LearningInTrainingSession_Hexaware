package Day_20.code;

public class ThreadMain {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        t1.start();
        MyThread2 t2 = new MyThread2();
        t2.start();
        Clock t3 = new Clock();
        t3.start();
    }
}
