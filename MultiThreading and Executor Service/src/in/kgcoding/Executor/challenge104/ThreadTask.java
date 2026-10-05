package in.kgcoding.Executor.challenge104;

public class ThreadTask implements Runnable{
    @Override
    public void run() {
        System.out.printf("\nStarting the execution of %s", Thread.currentThread().getName());
        try {
            Thread.sleep(getNum());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.printf("\nEnding the execution of %s", Thread.currentThread().getName());
    }
    int getNum (){
        return (int)(Math.random() * 5 + 1);
    }
}
