package LearnJava8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * Demonstrates Java 8's built-in {@link Consumer} functional interface, which represents
 * an operation that accepts a single input argument and returns no result: {@code void accept(T t)}.
 * Commonly used for side-effect operations like printing, logging, or updating state.
 */
public class ConsumerInFunction {
    public static void main(String[] args) {
        // 1. Basic Consumer that takes a String and prints it to the console.
        // 'n -> System.out.println(n)' implements Consumer's single abstract method: accept(T).
        // (Can also be written using a method reference: System.out::println)
        Consumer<String> consume = n -> System.out.println(n);
        consume.accept("Malhar"); // Prints: Malhar

        // 2. Consumer that accepts a List<Integer>, iterates over each element,
        // and prints the element added to 100 without returning anything.
        Consumer<List<Integer>> list = m -> {
            for (Integer i : m) {
                System.out.println(i + 100);
            }
        };

        // Executes the Consumer on the provided list; prints values 101 through 109 on separate lines.
        list.accept(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
    }
}