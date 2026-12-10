package Day_20.code;


class BankAccount {
    private int balance = 10000;
    public synchronized void withdraw(int amount) {
        System.out.println("Withdrawal Started");
        try {
            System.out.println("Checking Account Balance...");
            Thread.sleep(2000);
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawal Successful");
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient Balance");
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public synchronized void deposit(int amount) {

        System.out.println("Deposit Started");

        balance += amount;

        System.out.println("Deposit Successful");
        System.out.println("Updated Balance: " + balance);
    }
}

public class MoneyTransaction {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Thread t1 = new Thread(() -> {account.withdraw(3000);});

        Thread t2 = new Thread(() -> {account.deposit(5000);});

        // NEW STATE
        System.out.println("T1 State: " + t1.getState());
        System.out.println("T2 State: " + t2.getState());

        // RUNNABLE STATE
        t1.start();
        t2.start();

        try {
            Thread.sleep(500);

            System.out.println("T1 State: " + t1.getState());
            System.out.println("T2 State: " + t2.getState());

            // WAITING STATE
            t1.join();
            t2.join();

        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // TERMINATED STATE
        System.out.println("T1 State: " + t1.getState());
        System.out.println("T2 State: " + t2.getState());

        System.out.println("All Transactions Completed");
    }
}

