package in.kgcoding.MultiThreading.challenge100;



public class Threading extends Thread  {
    @Override
    public void run()  {
        System.out.printf("Thread is starting to execute %s\n", getState());


        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Thread is going to die.");
    }
}
