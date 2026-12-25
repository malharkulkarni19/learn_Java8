package LearnJava8;

/**
 * Contrasts Java 8 interface {@code static} utility methods with {@code default} instance methods.
 */
interface Aa {
    // Static interface methods belong strictly to the interface itself.
    // They are NOT inherited by implementing classes and cannot be overridden.
    static void sayHello() {
        System.out.println("A says Hello");
    }

    // Default methods are inherited by implementing cla+sses as instance methods
    // and can be called via an object reference (or overridden if needed).
    default void late() {
        System.out.println("B says Hello");
    }
}

/**
 * Demonstrates the proper invocation rules for interface static and default methods.
 */
public class Staticmethod implements Aa {
    public static void main(String[] args) {
        Staticmethod method = new Staticmethod();

        // INVALID (Compile-time error): Static interface methods are not inherited by
        // implementing classes, so they cannot be called on an instance or subclass name.
        // method.sayHello();
        // Staticmethod.sayHello();

        // VALID: Static interface methods must be invoked using the interface name directly.
        Aa.sayHello();

        // VALID: Default methods are inherited and invoked on an instance of the implementing class.
        method.late();
    }
}