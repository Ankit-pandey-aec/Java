package in.kgcoding.Executor.challenge104;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MultiThreadedExecutor {
    public static void main(String[] args) throws InterruptedException {
        try (ExecutorService service = Executors.newFixedThreadPool(2)) {
            for (int i = 0; i < 10; i++) {
                ThreadTask task = new ThreadTask();
                service.submit(task);
            }


            service.shutdown();
            if (!service.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("*********");
                service.shutdownNow();
            }
        }
    }
}
