package LearnJava8;

/**
 * First interface providing a default sayHello() implementation.
 */
interface A {
    default void sayHello() {
        System.out.println("A says Hello");
    }
}

/**
 * Second interface providing a conflicting default sayHello() implementation.
 */
interface B {
    default void sayHello() {
        System.out.println("B says Hello");
    }
}

/**
 * Demonstrates how Java 8 resolves the "Diamond Problem" (multiple inheritance ambiguity)
 * when a class implements two interfaces with identical default method signatures.
 */
public class TwoInterfaces implements A, B {
    public static void main(String[] args) {
        TwoInterfaces two = new TwoInterfaces();

        // Calls the explicitly resolved sayHello() method in TwoInterfaces
        two.sayHello();
    }

    // Because both A and B define default sayHello(), the compiler forces TwoInterfaces
    // to override the method to resolve the ambiguity.
    @Override
    public void sayHello() {
        // Explicitly invokes Interface B's default implementation using 'InterfaceName.super.method()'
        B.super.sayHello();

        // Adds custom logic specific to this implementing class
        System.out.println("++ added my own imlementation");
    }
}