import java.util.concurrent.Callable;

public class Task implements Callable<String> {

    private int taskId;

    public Task(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public String call() throws Exception {
        System.out.println("Task " + taskId + " started by " + Thread.currentThread().getName());

        // Simulate some work
        Thread.sleep(1000);

        // Simulate failure for one task
        if (taskId == 5) {
            throw new RuntimeException("Error in Task " + taskId);
        }

        System.out.println("Task " + taskId + " completed.");
        return "Result of Task " + taskId;
    }
}
