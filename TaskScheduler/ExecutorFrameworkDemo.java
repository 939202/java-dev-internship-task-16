import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ExecutorFrameworkDemo {

    public static void runExecutor() {

        ExecutorService executor = Executors.newFixedThreadPool(4);

        long start = System.currentTimeMillis();

        List<Future<String>> futures = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            futures.add(executor.submit(new Task(i)));
        }

        for (Future<String> future : futures) {
            try {
                System.out.println(future.get());
            } catch (ExecutionException e) {
                System.out.println("Handled Exception: " + e.getCause().getMessage());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        executor.shutdown();

        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }

        long end = System.currentTimeMillis();
        System.out.println("ExecutorService Time: " + (end - start) + " ms");
    }
}
