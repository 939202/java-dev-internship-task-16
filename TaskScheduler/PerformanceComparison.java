public class PerformanceComparison {

    public static void compare() {

        System.out.println("===== Traditional Threads Execution =====");
        TraditionalThreads.runTraditional();

        System.out.println("\n===== Executor Framework Execution =====");
        ExecutorFrameworkDemo.runExecutor();
    }
}
