package LearnJava8;

import java.util.function.Function;

/**
 * Demonstrates {@link Function} chaining using {@code andThen()}, {@code compose()},
 * and the static {@code Function.identity()} method.
 */
public class ComposeInFunction {
    public static void main(String[] args) {
        // Multiplies the input by 2
        Function<Integer, Integer> function1 = x -> x * 2;

        // Cubes the input (x^3)
        Function<Integer, Integer> function2 = x -> x * x * x;

        // andThen() executes LEFT-TO-RIGHT: function1 first, then function2
        // 2 -> (2 * 2 = 4) -> (4 * 4 * 4 = 64)
        System.out.println(function1.andThen(function2).apply(2)); // Prints: 64

        // andThen() executes LEFT-TO-RIGHT: function2 first, then function1
        // 2 -> (2 * 2 * 2 = 8) -> (8 * 2 = 16)
        System.out.println(function2.andThen(function1).apply(2)); // Prints: 16

        // compose() executes RIGHT-TO-LEFT: function2 first, then function1
        // (Equivalent to function2.andThen(function1))
        // 2 -> (2 * 2 * 2 = 8) -> (8 * 2 = 16)
        System.out.println(function1.compose(function2).apply(2)); // Prints: 16

        // Function.identity() returns a Function that always returns its input argument unchanged (x -> x).
        // Commonly used in Stream API methods like Collectors.toMap() when you want the object itself as the value.
        Function<String, String> identityFunc = Function.identity();
        System.out.println(identityFunc.apply("Malhar")); // Prints: Malhar
    }
}