package in.kgcoding.Executor.Challenge105;

import java.util.concurrent.Callable;

public class FactorialCalculator implements Callable<Long> {
    private final long num;

    public FactorialCalculator(long num) {
        this.num = num;
    }

    @Override
    public Long call() throws Exception {
        //System.out.printf("Executing %s\n", Thread.currentThread().getName());
        Thread.sleep(2000);
        if (num <= 2) return num;

        long result = 1;
        for (int i = 2; i <= num ; i++) {
            result *= i;
        }
        return result;
    }
}
