
import java.util.*;
import java.util.stream.*;

public class StreamDemo {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        // Using traditional loop
        System.out.println("Using Loop:");

        for (int n : numbers) {
            if (n > 20) {
                System.out.println(n);
            }
        }

        // Using Stream API
        System.out.println("Using Stream:");

        List<Integer> result = numbers.stream()
                .filter(n -> n > 20)
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println(result);

        // Terminal operations
        long count = numbers.stream()
                .filter(n -> n > 20)
                .count();

        System.out.println("Count: " + count);

        int sum = numbers.stream()
                .mapToInt(n -> n)
                .sum();

        System.out.println("Sum: " + sum);
    }
}
