package LearnJava8;

import java.util.function.BiPredicate;

/**
 * Demonstrates Java 8's built-in {@link BiPredicate} functional interface, which represents
 * a boolean-valued function of TWO arguments: {@code boolean test(T t, U u)}.
 * It is the two-argument counterpart to {@link java.util.function.Predicate}.
 */
public class BiPedicateLearn {
    public static void main(String[] args) {
        // 1. BiPredicate taking two Integers and returning true if both are even.
        // '(x, y) -> ...' implements BiPredicate's single abstract method: test(T, U).
        BiPredicate<Integer, Integer> biPredicate = (x, y) -> x % 2 == 0 && y % 2 == 0;

        // Evaluates (2, 4): both are even, so it prints: true
        System.out.println(biPredicate.test(2, 4));

        // 2. BiPredicate with two different input types: String and Integer.
        // Checks if the length of the given String equals the provided Integer.
        // Note: Assumes 'str' is non-null to avoid a NullPointerException.
        BiPredicate<String, Integer> calcLength = (str, x) -> str.length() == x;

        // Evaluates ("Malhar", 6): length of "Malhar" is 6, so it prints: true
        System.out.println(calcLength.test("Malhar", 6));
    }
}