package LearnJava8;

/**
 * Demonstrates creating threads with a Java 8 lambda expression implementing {@link Runnable},
 * and highlights the critical difference between {@code start()} and {@code run()}.
 */
public class ThreadsUsingLambda {
    public static void main(String[] args) {
        // Define the task as a lambda expression for Runnable's single abstract method: void run().
        // Prints the name of the thread executing this block.
        Runnable task = () -> {
            System.out.println("Started thread on: " + Thread.currentThread().getName());
        };

        // Pass the Runnable lambda directly to Thread constructors
        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        // start() spawns a NEW thread of execution (e.g., Thread-0) and invokes task.run() on it asynchronously.
        thread1.start();

        // run() does NOT start a new thread! It executes synchronously on the current calling thread ('main'),
        // behaving like a normal method call. Output will show: "Started thread on: main".
        thread2.run();
    }
}