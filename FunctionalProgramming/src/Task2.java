import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;

public class Task2 {
    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        Predicate<Integer> isOdd = n -> n % 2 != 0;

        Function<Integer, Integer> doubleNumber = n -> n * 2;

        int sum = numbers.stream()
                .filter(isOdd)
                .map(doubleNumber)
                .reduce(0, (a, b) -> a + b);

        System.out.println("Sum: " + sum);
    }
}