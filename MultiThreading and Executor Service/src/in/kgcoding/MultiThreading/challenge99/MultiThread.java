package in.kgcoding.MultiThreading.challenge99;

public class MultiThread extends Thread {
    private final char aChar;

    public MultiThread(char aChar) {
        this.aChar = aChar;
    }

    @Override
    public void run() {
        for (int i = 1; i <=1000; i++) {
            System.out.printf("%d%c ", i, aChar);
        }
        System.out.println(Thread.currentThread().getName());
    }
}
