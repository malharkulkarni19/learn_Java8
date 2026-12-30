import java.util.Optional;

/**
 * Demonstrates Java 8's {@link Optional} class (part of {@code java.util}), a container object
 * used to represent the presence or absence of a non-null value and help prevent
 * {@link NullPointerException}s.
 */
public class LearnOptionalClass {
    public static void main(String[] args) {
        // Calls getname(2), which returns Optional.empty() because the underlying value is null
        Optional<String> getname = getname(2);

        // 1. Traditional check using isPresent() before calling get()
        // Avoid calling get() directly without checking first, or it will throw NoSuchElementException
        if (getname.isPresent()) {
            System.out.println(getname.get());
        }

        // 2. Functional approach using ifPresent(Consumer):
        // Executes the lambda only if a value is present; does nothing here since Optional is empty.
        // (Can also be written using a method reference: getname.ifPresent(System.out::println);)
        getname.ifPresent(x -> System.out.println(x));
    }

    /**
     * Simulates looking up a name by ID that might be missing (null).
     */
    private static Optional<String> getname(int i) {
        String name = null;

        // Optional.ofNullable(value) returns an Optional containing the value if non-null,
        // or Optional.empty() if the value is null.
        // (By contrast, Optional.of(name) would immediately throw a NullPointerException.)
        return Optional.ofNullable(name);
    }
}