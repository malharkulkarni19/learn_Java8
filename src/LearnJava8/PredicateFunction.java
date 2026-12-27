package LearnJava8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/**
 * Demonstrates Java 8's built-in {@link Predicate} functional interface, including
 * {@code test()}, default chaining methods ({@code and()}, {@code or()}, {@code negate()}),
 * and the static utility method {@code Predicate.isEqual()}.
 */
public class PredicateFunction {
    public static void main(String[] args) {
        // 1. Basic Predicate using a Float comparison
        Predicate<Float> salary = x -> x > 1000;
        System.out.println("Salary > 1000: " + salary.test(1000.001F)); // true

        // 2. Filtering a list with Predicate and negate()
        Predicate<Integer> isEven = y -> y % 2 == 0;
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        System.out.print("Odd numbers: ");
        for (Integer i : numbers) {
            if (isEven.negate().test(i)) {
                System.out.print(i + " "); // Prints: 1 3 5
            }
        }
        System.out.println();

        // 3. Chaining Predicates with .and() and .or()
        // Note: Assumes the input string is non-null and non-empty.
        Predicate<String> startsWithLetterV = x -> x.toLowerCase().charAt(0) == 'v';
        Predicate<String> endsWithLetterL = x -> x.toLowerCase().charAt(x.length() - 1) == 'l';

        // Logical AND: true only if BOTH conditions pass
        Predicate<String> andPredicate = startsWithLetterV.and(endsWithLetterL);
        System.out.println("Starts with V AND ends with L (Vipul): " + andPredicate.test("Vipul")); // true
        System.out.println("Starts with V AND ends with L (Vishal): " + andPredicate.test("Vishal")); // true
        System.out.println("Starts with V AND ends with L (Vijay): " + andPredicate.test("Vijay")); // false

        // Logical OR: true if AT LEAST ONE condition passes (short-circuits if first is true)
        Predicate<String> orPredicate = startsWithLetterV.or(endsWithLetterL);
        System.out.println("Starts with V OR ends with L (Vipul): " + orPredicate.test("Vipul")); // true
        System.out.println("Starts with V OR ends with L (Vijay): " + orPredicate.test("Vijay")); // true
        System.out.println("Starts with V OR ends with L (Rahul): " + orPredicate.test("Rahul")); // true
        System.out.println("Starts with V OR ends with L (Aditya): " + orPredicate.test("Aditya")); // false

        // 4. Static method Predicate.isEqual()
        // Returns a Predicate that tests equality according to Objects.equals(targetRef, object),
        // so it is null-safe and works with any object type.
        Predicate<String> isVipul = Predicate.isEqual("Vipul");
        System.out.println("isEqual('Vipul') with 'Vipul': " + isVipul.test("Vipul")); // true
        System.out.println("isEqual('Vipul') with 'vipul': " + isVipul.test("vipul")); // false (case-sensitive)
        System.out.println("isEqual('Vipul') with null: " + isVipul.test(null));       // false (null-safe)
    }
}