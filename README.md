
# Executor Framework – Task Scheduler
📌 Objective

This project demonstrates the use of the Java Executor Framework to manage and schedule multiple tasks efficiently using thread pools. It also compares performance with traditional thread creation.

🛠 Concepts Used

ExecutorService

Fixed Thread Pool

Callable

Runnable

Future

Exception Handling

Graceful Shutdown

Performance Comparison

🔍 Why Executor Framework?

Traditional thread creation:

Creates too many threads

High memory usage

Hard to manage lifecycle

Executor Framework:

Reuses threads (Thread Pool)

Better performance

Easier task management

Built-in lifecycle control

🧵 Types of Thread Pools

Fixed Thread Pool

Cached Thread Pool

Single Thread Executor

Scheduled Thread Pool

🔄 Runnable vs Callable
Runnable	Callable
No return value	Returns result
Cannot throw checked exception	Can throw exception
📊 Performance Comparison

The same 10 tasks were executed using:

Traditional Threads

ExecutorService (Fixed Thread Pool)

Example Output:

Traditional Threads Time: 1200 ms
ExecutorService Time: 1000 ms


ExecutorService performs better due to thread reuse and pooling.

🛑 Graceful Shutdown

ExecutorService is shut down using:

executor.shutdown();
executor.awaitTermination();


This ensures:

All submitted tasks complete

No new tasks accepted

Resources released properly

▶ How To Run
javac *.java
java Main

📁 Project Structure
Main.java
Task.java
TraditionalThreads.java
ExecutorFrameworkDemo.java
PerformanceComparison.java

🎯 Conclusion

The Executor Framework provides:

Better scalability

Efficient thread management

Improved performance

Easier error handling

It is the recommended approach for concurrent task execution in real-world Java applications.
