package LearnJava8;

public class LearnLambdaBasics {
    public static void main(String[] args) {
        // Runnable is a @FunctionalInterface containing a single abstract method: void run().
        // Instead of writing a verbose anonymous inner class, we use a lambda expression () -> ...
        // where '()' represents the zero parameters required by run().
        Runnable greet = () -> System.out.printf("Hello and welcome!");

        // Executes the lambda body defined above (runs on the main thread since no new Thread was started).
        greet.run();
    }
}
