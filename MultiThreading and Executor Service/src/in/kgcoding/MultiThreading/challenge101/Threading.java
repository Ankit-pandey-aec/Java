package in.kgcoding.MultiThreading.challenge101;

public class Threading extends Thread{
    @Override
    public void run() {
        System.out.printf("Starting %s\n", getName());
        System.out.printf("Terminating %s\n", getName());

    }
}
