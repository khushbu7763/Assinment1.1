
import java.util.ArrayList;
import java.util.Arrays;

public class Task2 {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>(
                Arrays.asList(10, 5, 8, 20, 15, 3, 12));

        System.out.println("Original list: " + numbers);

        // Remove even numbers
        numbers.removeIf(n -> n % 2 == 0);

        System.out.println("Odd numbers: " + numbers);

        // Double odd numbers
        numbers.replaceAll(n -> n * 2);

        System.out.println("Doubled numbers: " + numbers);

        // Calculate sum
        int[] sum = {0};

        numbers.forEach(n -> sum[0] += n);

        System.out.println("Sum: " + sum[0]);

        // Experiment: Multiply remaining numbers by 3
        numbers.replaceAll(n -> n * 3);

        System.out.println("Experiment: " + numbers);
    }
}
