import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LambdaRefactor {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie", "Dave"));
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        // 1. Sort list of strings by length
        System.out.println("--- Task 1: Sort by length ---");
      
        // Refactored:
        names.sort(Comparator.comparingInt(String::length));
        System.out.println(names);

        // 2. Filter even numbers
        System.out.println("\n--- Task 2: Filter evens ---");
      
        // Refactored:
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evens);

        // 3. Print each element
        System.out.println("\n--- Task 3: Print elements ---");
       
        // Refactored:
        names.forEach(System.out::println);

        // 4. Create thread
        System.out.println("\n--- Task 4: Thread ---");
       
        // Refactored:
        Thread t = new Thread(() -> System.out.println("Running"));
        t.start();
        try {
            t.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 5. Transform strings to uppercase
        System.out.println("\n--- Task 5: To Uppercase ---");
      
        // Refactored:
        List<String> upper = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println(upper);
    }
}
