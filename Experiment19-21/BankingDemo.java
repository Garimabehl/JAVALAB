
class Bank extends Thread {

    static int balance = 1000;

    Bank(String name, int priority) {
        setName(name);
        setPriority(priority);
    }

    public void run() {

        synchronized (Bank.class) {
            System.out.println("Thread Name: " + getName());
            System.out.println("Priority: " + getPriority());

            balance = balance + 500;

            System.out.println("500 deposited by " + getName());
            System.out.println("Current Balance: " + balance);
            System.out.println("--------------------");
        }
    }
}

public class BankingDemo {
    public static void main(String[] args) {

        Bank t1 = new Bank("Customer 1", 3);
        Bank t2 = new Bank("Customer 2", 5);
        Bank t3 = new Bank("Customer 3", 8);

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Final Balance: " + Bank.balance);
    }
}
