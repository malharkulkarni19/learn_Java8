package LearnJava8.AnynoymsInnerClass;

/**
 * Demonstrates using an Anonymous Inner Class to provide a one-time implementation
 * of an interface (or abstract class) that has multiple abstract methods.
 *
 * <p>Note: Because {@code Employee} defines two abstract methods ({@code getSalary()}
 * and {@code getDesignation()}), it is NOT a {@code @FunctionalInterface} and therefore
 * cannot be replaced with a Java 8 lambda expression—an anonymous inner class is required.</p>
 */
public class MainCompany {
    public static void main(String[] args) {
        // Instantiates an unnamed (anonymous) class that implements the Employee interface
        // and immediately overrides its abstract methods inline.
        Employee employee = new Employee() {
            @Override
            public String getSalary() {
                return "10";
            }

            @Override
            public String getDesignation() {
                return "Software Engineer";
            }
        }; // Semicolon is required to terminate the variable assignment statement.

        // Calls the overridden methods on the anonymous inner class instance
        System.out.println(employee.getSalary() + " is salary and designation is -> " + employee.getDesignation());
    }
}