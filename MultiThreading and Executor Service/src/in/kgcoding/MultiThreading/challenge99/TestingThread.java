package in.kgcoding.MultiThreading.challenge99;

public class TestingThread {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        System.out.println("Start of program");
        MultiThread t1 = new MultiThread('*');
        MultiThread t2 = new MultiThread('#');

        t1.start();
        System.out.println("Middle of program");
        t2.start();
        System.out.println("End of program");
        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());;
        }

        long endTime = System.currentTimeMillis();
        System.out.printf("total time taken %d",(endTime - startTime));
    }
}
