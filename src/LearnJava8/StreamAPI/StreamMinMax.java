package LearnJava8.StreamAPI;

import java.util.stream.Stream;

/**
 * Demonstrates finding the maximum (or minimum) element in a Java 8 Stream
 * using {@code max(Comparator)} along with {@code Stream.iterate()}, {@code map()},
 * {@code distinct()}, and {@code peek()}.
 */
public class StreamMinMax {
    public static void main(String[] args) {
        Integer collect = Stream.iterate(0, x -> x + 1) // Generates infinite sequence: 0, 1, 2, 3, ...
                .limit(101)                             // Limits stream to 101 elements: 0 through 100
                .map(x -> x / 20)                       // Integer division maps values to buckets: 0, 1, 2, 3, 4, 5
                .distinct()                             // Keeps only unique values: [0, 1, 2, 3, 4, 5]
                .peek(System.out::println)              // Prints each distinct element as it flows through the pipeline
                .max((a, b) -> a - b)                   // Terminal op: compares elements in ascending order and returns Optional<Integer> containing the max (5)
                // (Tip: Integer::compare is preferred over (a, b) -> a - b to avoid overflow)
                .get();                                 // Extracts the value from the Optional (use orElse()/ifPresent() in production to avoid NoSuchElementException)

        // Prints: Last element: 5
        System.out.println("Last element: " + collect);
    }
}