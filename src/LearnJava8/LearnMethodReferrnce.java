package LearnJava8;

import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates Java 8 Method References using a reference to an instance method
 * of a particular object ({@code instance::methodName}).
 *
 * <p>Method references provide a shorthand syntax for lambda expressions that
 * simply call an existing method without modifying the arguments.</p>
 */
public class LearnMethodReferrnce {
    public static void main(String[] args) {
        // Create an instance of the class so we can reference its non-static print() method
        LearnMethodReferrnce learn = new LearnMethodReferrnce();

        List<String> students = Arrays.asList("Alice", "Bob", "Charlie");

        // forEach() expects a Consumer<String> (a function that takes a String and returns void).
        // 'learn::print' is a method reference that is functionally equivalent to the lambda:
        // s -> learn.print(s)
        // Prints each name on a new line: Alice, Bob, Charlie
        students.forEach(learn::print);
    }

    // Instance method whose signature (String -> void) matches Consumer<String>.accept(String)
    public void print(String s) {
        System.out.println(s);
    }
}