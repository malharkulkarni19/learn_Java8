package LearnJava8.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Demonstrates core Java 8 Stream API intermediate operations ({@code filter}, {@code map},
 * {@code distinct}, {@code sorted}, {@code limit}, {@code skip}, {@code peek}),
 * stream generation via {@code Stream.iterate()}, and terminal collection via {@code collect()}.
 */
public class StreamsBasics {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(99, 23, 54, 76, 87, 78, 98, 95, 45, 23, 24, 42, 76, 98, 87, 56);

        // 1. Stream pipeline combining multiple intermediate operations and a terminal collect()
        List<Integer> collect = list.stream()
                .filter(x -> x % 2 == 0)         // Keeps only even numbers: [54, 76, 78, 98, 24, 42, 76, 98, 56]
                .map(x -> x / 2)                 // Divides each by 2: [27, 38, 39, 49, 12, 21, 38, 49, 28]
                .distinct()                      // Removes duplicates: [27, 38, 39, 49, 12, 21, 28]
                .sorted((a, b) -> (b - a))       // Sorts in descending order: [49, 39, 38, 28, 27, 21, 12]
                .limit(3)                        // Takes the first 3 elements: [49, 39, 38]
                .skip(1)                         // Skips the first 1 element: [39, 38]
                .collect(Collectors.toList());   // Terminal operation: gathers results into a List

        // Prints: [39, 38]
        System.out.println(collect);

        // 2. Starting a new stream from the previous result (since streams cannot be reused)
        List<Integer> collect1 = collect.stream()
                .map(x -> x / 2)                 // Integer division: 39 / 2 = 19, 38 / 2 = 19
                .collect(Collectors.toList());

        // Prints: [19, 19]
        System.out.println(collect1);

        // 3. Generating an infinite sequential stream using Stream.iterate()
        List<Integer> collect2 = Stream.iterate(0, m -> m + 1) // Starts at 0, increments by 1: 0, 1, 2, 3...
                .limit(51)                                     // Restricts the infinite stream to 0..50 (51 elements)
                .skip(1)                                       // Skips 0, leaving 1..50
                .filter(x -> x % 2 == 0)                       // Keeps only even numbers: 2, 4, 6, ..., 50
                .peek(x -> System.out.print(x + " "))          // Intermediate op used for debugging/side effects; prints each even number
                .collect(Collectors.toList());                 // Triggers execution of the lazy stream pipeline

        // System.out.println(collect2);
    }
}