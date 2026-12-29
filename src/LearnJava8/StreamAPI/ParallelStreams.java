package LearnJava8.StreamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * Demonstrates Java 8 Parallel Streams using {@code parallelStream()} and {@code stream().parallel()}.
 * Parallel streams split data into multiple chunks and process them concurrently using the
 * common {@link java.util.concurrent.ForkJoinPool}.
 */
public class ParallelStreams {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        // 1. Creates a parallel stream directly from the collection using parallelStream().
        // mapToInt(Integer::intValue) converts Stream<Integer> to a primitive IntStream to avoid boxing overhead,
        // and sum() computes the total (45) across worker threads.
        // Note: 'sum' is computed here  but not printed yet.
        int sum = list.parallelStream()
                .mapToInt(Integer::intValue)
                .sum();

        // 2. Converts an existing sequential stream into a parallel stream using .parallel().
        // forEach() executes concurrently across multiple threads, so output order is NOT guaranteed
        // (unlike forEachOrdered(), which preserves encounter order at the cost of some parallelism).
        list.stream()
                .parallel()
                .forEach(System.out::println);
    }
}