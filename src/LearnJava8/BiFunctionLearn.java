package LearnJava8;

import java.util.function.BiFunction;

/**
 * Demonstrates Java 8's built-in {@link BiFunction} functional interface, which accepts
 * TWO arguments of types T and U, and produces a result of type R: {@code R apply(T t, U u)}.
 * It is the two-argument counterpart to {@link java.util.function.Function}.
 */
public class BiFunctionLearn {
    public static void main(String[] args) {
        // BiFunction<FirstInputType, SecondInputType, ReturnType>:
        // Takes two Strings and returns the sum of their lengths as an Integer.
        // '(x, y) -> ...' implements BiFunction's single abstract method: apply(T, U).
        // Note: Assumes both strings are non-null to avoid a NullPointerException.
        BiFunction<String, String, Integer> combine = (x, y) -> x.length() + y.length();

        // Evaluates ("Malhar", "Kulkarni"): 6 + 8 = 14
        // Prints: 14
        System.out.println(combine.apply("Malhar", "Kulkarni"));
    }
}