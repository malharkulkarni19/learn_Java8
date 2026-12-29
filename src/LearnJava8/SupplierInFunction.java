package LearnJava8;

import java.util.function.Supplier;

/**
 * Demonstrates Java 8's built-in {@link Supplier} functional interface, which represents
 * a supplier of results that takes no arguments and returns a value of type T: {@code T get()}.
 * Commonly used for lazy generation, default values, or providing data on demand.
 */
public class SupplierInFunction {
    public static void main(String[] args) {
        // Defines a Supplier that takes zero parameters '()' and always returns "Malhar".
        // The lambda implements Supplier's single abstract method: get().
        Supplier<String> name = () -> "Malhar";

        // Calls get() to retrieve the supplied value; prints: Malhar
        System.out.println(name.get());
    }
}