package LearnJava8;

/**
 * Demonstrates that Java 8 interfaces can contain {@code static} methods,
 * including a valid {@code public static void main(String[] args)} entry point.
 */
public interface Waste {
    // Since Java 8, interfaces support static methods with concrete bodies.
    // Because main() is public, static, and void with String[] args, the JVM
    // can execute this interface directly without needing an implementing class.
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}