package in.kgcoding.Executor.Challenge105;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExecutor {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        try (ExecutorService service = Executors.newFixedThreadPool(2)) {
            List<Future<Long>> list = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                FactorialCalculator task = new FactorialCalculator(i);
                list.add(service.submit(task));
            }
            for (Future<Long> future : list) {
                System.out.printf("The result is %d\n", future.get());
            }
        }
    }
}
