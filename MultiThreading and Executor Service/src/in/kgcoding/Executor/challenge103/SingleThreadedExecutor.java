package in.kgcoding.Executor.challenge103;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadedExecutor {
    public static void main(String[] args) {
        try (ExecutorService service = Executors.newSingleThreadExecutor();){

            service.submit(() -> {for (int i = 1; i <=10 ; i++)
                System.out.println(i);});
        }

    }
}
