package in.kgcoding.MultiThreading.challenge100;

public class ThreadTest {
    public static void main(String[] args) throws InterruptedException {
        Threading t1 = new Threading();
        System.out.println(t1.getState());
        t1.start();
        t1.join();
        System.out.println(t1.getState());


    }
}
