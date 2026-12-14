import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {

    private final Map<String, Double> items = new HashMap<>();

    // Add an item to the cart
    public void addItem(String name, double price) {
        items.put(name, price);
    }

    // Remove an item from the cart
    public void removeItem(String name) {
        items.remove(name);
    }

    // Return the number of items
    public int getItemCount() {
        return items.size();
    }

    // Calculate the total price
    public double calculateTotal() {
        double total = 0.0;

        for (double price : items.values()) {
            total += price;
        }

        return total;
    }
}