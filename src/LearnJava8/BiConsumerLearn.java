package LearnJava8;

import java.util.function.BiConsumer;

/**
 * Demonstrates Java 8's built-in {@link BiConsumer} functional interface, which accepts
 * TWO input arguments of types T and U and returns no result: {@code void accept(T t, U u)}.
 * It is the two-argument counterpart to {@link java.util.function.Consumer}.
 */
public class BiConsumerLearn {
    public static void main(String[] args) {
        // BiConsumer<FirstInputType, SecondInputType>:
        // Takes two Integers and prints their sum to the console without returning anything.
        // '(x, y) -> ...' implements BiConsumer's single abstract method: accept(T, U).
        BiConsumer<Integer, Integer> add = (x, y) -> System.out.println(x + y);

        // Executes the BiConsumer with 2 and 3; prints: 5
        add.accept(2, 3);
    }
}