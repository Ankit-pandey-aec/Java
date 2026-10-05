package in.kgcoding.MultiThreading.challenge101;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Threading t0 = new Threading();
        Threading t1 = new Threading();
        Threading t2 = new Threading();
        System.out.printf("Starting %s\n", Thread.currentThread().getName());
        t0.start();
        t0.join();
        t1.start();
        t1.join();
        t2.start();
        t2.join();
        System.out.printf("Terminating %s\n", Thread.currentThread().getName());
    }
}
