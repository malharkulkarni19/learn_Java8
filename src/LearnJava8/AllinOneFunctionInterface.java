package LearnJava8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Demonstrates combining all four core Java 8 functional interfaces:
 * {@link Predicate}, {@link Function}, {@link Consumer}, and {@link Supplier}.
 */
public class AllinOneFunctionInterface {
    public static void main(String[] args) {
        // Predicate: Takes an Integer and returns a boolean (checks if the number is even)
        Predicate<Integer> predicate = x -> x % 2 == 0;

        // Function: Takes an Integer and returns an Integer (squares the number)
        Function<Integer, Integer> function = x -> x * x;

        // Consumer: Takes an Integer and returns nothing (prints the number to the console)
        Consumer<Integer> consumer = x -> System.out.println(x);

        // Supplier: Takes no arguments and returns an Integer (supplies 100)
        Supplier<Integer> supplier = () -> 100;

        // 1. supplier.get() supplies 100
        // 2. predicate.test(100) checks if 100 is even -> true
        if (predicate.test(supplier.get())) {
            // 3. supplier.get() supplies 100
            // 4. function.apply(100) squares it -> 10000
            // 5. consumer.accept(10000) prints: 10000
            consumer.accept(function.apply(supplier.get()));
        }
    }
}