
import java.util.ArrayList;
import java.util.Comparator;

public class Task1 {
    public static void main(String[] args) {

        ArrayList<Person> people = new ArrayList<>();

        people.add(new Person("John", 25, "New York"));
        people.add(new Person("Alice", 20, "London"));
        people.add(new Person("Bob", 30, "New York"));
        people.add(new Person("David", 22, "Helsinki"));
        people.add(new Person("Emma", 18, "New York"));

        // Sort by age
        Comparator<Person> byAge =
                (p1, p2) -> Integer.compare(p1.age, p2.age);

        people.sort(byAge);

        System.out.println("Sorted by age:");
        people.forEach(p -> System.out.println(
                p.name + " " + p.age + " " + p.city));

        // Filter by city
        people.removeIf(p -> !p.city.equals("New York"));

        System.out.println("\nFiltered by city:");
        people.forEach(p -> System.out.println(
                p.name + " " + p.age + " " + p.city));

        // Experiment: Sort by descending age
        people.sort((p1, p2) -> Integer.compare(p2.age, p1.age));

        System.out.println("\nDescending order:");
        people.forEach(p -> System.out.println(
                p.name + " " + p.age + " " + p.city));
    }
}
