public class TraditionalThreads {

    public static void runTraditional() {
        long start = System.currentTimeMillis();

        for (int i = 1; i <= 10; i++) {
            int taskId = i;
            Thread thread = new Thread(() -> {
                try {
                    System.out.println("Traditional Task " + taskId +
                            " started by " + Thread.currentThread().getName());
                    Thread.sleep(1000);
                    System.out.println("Traditional Task " + taskId + " completed.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
            thread.start();
        }

        long end = System.currentTimeMillis();
        System.out.println("Traditional Threads Time (approx): " + (end - start) + " ms");
    }
}
