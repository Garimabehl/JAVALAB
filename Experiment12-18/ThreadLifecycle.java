
class MyThread extends Thread {

    public void run() {
        try {
            System.out.println(getName() + " is Running");

            // yield() gives other threads a chance to execute
            Thread.yield();

            // sleep() pauses the current thread
            System.out.println(getName() + " is Sleeping");
            Thread.sleep(2000);

            System.out.println(getName() + " is Resumed");

        } catch (InterruptedException e) {
            System.out.println(getName() + " was Interrupted");
        }

        System.out.println(getName() + " is Terminated");
    }
}

public class ThreadLifecycle {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Thread 1");
        t2.setName("Thread 2");

        // NEW state
        System.out.println("State: " + t1.getState());

        // Start threads (RUNNABLE)
        t1.start();
        t2.start();

        try {
            // Interrupt Thread 2
            t2.interrupt();

            // join() makes main wait for both threads
            t1.join();
            t2.join();

        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        // TERMINATED state
        System.out.println("Thread 1: " + t1.getState());
        System.out.println("Thread 2: " + t2.getState());
    }
}
