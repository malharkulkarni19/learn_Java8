package LearnJava8;

/**
 * Interface demonstrating Java 8 'default' methods, which allow interfaces
 * to provide concrete method implementations without breaking existing implementing classes.
 */

interface parent {
    // 'default' keyword gives this interface method a body.
    // Implementing classes inherit this behavior automatically unless they override it.
    default void sayHello() {
        System.out.println("Hello and welcome!");
    }
}

/**
 * Implementing class that chooses to override the interface's default behavior.
 */
class child implements parent {
    // Overrides the default implementation provided by the 'parent' interface.
    // Note: Class methods always take precedence over interface default methods.
    @Override
    public void sayHello() {
        System.out.println("Hello and not welcome!");
    }
}

/**
 * Driver class to test overriding a default interface method.
 */
public class DefaultMethods {
    public static void main(String[] args) {
        child c = new child();

        // Invokes the overridden version in 'child', printing "Hello and not welcome!"
        c.sayHello();
    }
}