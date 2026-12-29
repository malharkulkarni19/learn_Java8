package LearnJava8;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

/**
 * Demonstrates Java 8's {@link UnaryOperator} and {@link BinaryOperator} functional interfaces,
 * which are specialized versions of {@link java.util.function.Function} and
 * {@link java.util.function.BiFunction} where the input(s) and output share the exact same type.
 */
public class UrinaryOperators {
    public static void main(String[] args) {
        // 1. UnaryOperator<T> extends Function<T, T>:
        // Takes one argument of type T and returns a result of the same type T.
        // Here, UnaryOperator<Integer> replaces Function<Integer, Integer>.
        UnaryOperator<Integer> check = x -> x * x;

        // Evaluates apply(5): 5 * 5 = 25; prints: 25
        System.out.println(check.apply(5));

        // 2. BinaryOperator<T> extends BiFunction<T, T, T>:
        // Takes two arguments of type T and returns a result of the same type T.
        // Here, BinaryOperator<Integer> replaces BiFunction<Integer, Integer, Integer>.
        BinaryOperator<Integer> add = (x, y) -> x + y;

        // Evaluates apply(1, 2): 1 + 2 = 3; prints: 3
        System.out.println(add.apply(1, 2));
    }
}