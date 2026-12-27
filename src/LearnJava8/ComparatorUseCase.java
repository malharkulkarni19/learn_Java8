package LearnJava8;

import java.util.*;

/**
 * Demonstrates using Java 8 lambda expressions to pass a custom {@link Comparator}
 * to sorted collections ({@link TreeSet} and {@link TreeMap}) for descending order sorting.
 */
public class ComparatorUseCase {
    public static void main(String[] args) {
        // TreeSet sorts elements in ascending (natural) order by default.
        // Here, we pass a Comparator lambda '(a, b) -> b - a' to sort in descending order.
        // Note: For arbitrary integers that could overflow, Integer.compare(b, a) is safer than b - a.
        Set<Integer> list1 = new TreeSet<>((a, b) -> b - a);

        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);

        // Prints: [4, 3, 2, 1]
        System.out.println(list1);

        // TreeMap sorts entries by their KEYS in ascending order by default.
        // Passing '(a, b) -> b - a' reverses the ordering so keys are sorted in descending order.
        Map<Integer, String> students = new TreeMap<>((a, b) -> b - a);

        students.put(1, "Aditya");
        students.put(2, "Nithin");
        students.put(3, "Suraj");

        // Prints: {3=Suraj, 2=Nithin, 1=Aditya}
        System.out.println(students);
    }
}