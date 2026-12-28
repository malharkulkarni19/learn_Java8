package LearnJava8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

/**
 * Simple POJO representing a student for filtering examples.
 */
class Students {
    private int id;
    private String name;

    public Students(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Students{id=" + id + ", name='" + name + "'}";
    }
}

/**
 * Demonstrates Java 8's built-in {@link Function} functional interface, which takes
 * one argument of type T and produces a result of type R via {@code R apply(T t)}.
 */
public class FunctionInFunctionalInterface {
    public static void main(String[] args) {
        // 1. Function<InputType, ReturnType>: takes a String and returns its length as an Integer.
        // 'x -> x.length()' implements Function's single abstract method: apply(T).
        Function<String, Integer> calcLength = x -> x.length();
        System.out.println("Length of 'Malhar': " + calcLength.apply("Malhar")); // Prints: 6

        // 2. Function that takes a String and returns its first 5 characters.
        // Note: Assumes the input string has at least 5 characters to avoid StringIndexOutOfBoundsException.
        Function<String, String> firstFiveChars = s -> s.substring(0, 5);
        System.out.println("First 5 chars of 'Devendra': " + firstFiveChars.apply("Devendra")); // Prints: Deven

        // 3. Helper Function to extract the first 3 characters for prefix matching ("vip").
        // Uses Math.min() so names shorter than 3 characters won't throw an exception.
        Function<String, String> firstThreeChars = s -> s.substring(0, Math.min(s.length(), 3));

        // 4. Function that takes a List<Students> and returns a filtered List<Students>
        // containing only students whose names start with "vip" (case-insensitive).
        Function<List<Students>, List<Students>> studentsWithVipPrefix = list -> {
            List<Students> result = new ArrayList<>();
            for (Students s : list) {
                // Reuses the firstThreeChars Function via .apply()
                if (firstThreeChars.apply(s.getName()).equalsIgnoreCase("vip")) {
                    result.add(s);
                }
            }
            return result; // return statement must stay INSIDE the lambda block
        }; // Semicolon closes the Function assignment

        // Sample student data
        List<Students> studentsList = Arrays.asList(
                new Students(1, "Vipul"),
                new Students(2, "Vipin"),
                new Students(3, "Devendra"),
                new Students(4, "Malhar"),
                new Students(5, "Viplav")
        );
        // Apply the Function to filter the list
        List<Students> filteredStudents = studentsWithVipPrefix.apply(studentsList);
        System.out.println("Students starting with 'Vip': " + filteredStudents);

        // Function that converts the input String to uppercase.
        Function<String, String> name = m -> m.toUpperCase();

        // Function that extracts the first 3 characters of the input String.
        // Note: Assumes the string has at least 3 characters to avoid StringIndexOutOfBoundsException.
        Function<String, String> name2 = n -> n.substring(0, 3);

        // Chains the two Functions using default method .andThen():
        // 1. First applies 'name' to "Vipul" -> "VIPUL"
        // 2. Passes that result to 'name2'  -> "VIP"
        // Prints: VIP
        System.out.println(name.andThen(name2).apply("Vipul"));
    }
}