import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

// Tests adding, removing and calculating item prices.
public class ShoppingCartTest {

    @Test
    @DisplayName("Add items to cart")
    void testAddItem() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Apple", 1.0);
        cart.addItem("Banana", 0.5);

        assertEquals(2, cart.getItemCount());
    }

    @Test
    @DisplayName("Remove item from cart")
    void testRemoveItem() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Apple", 1.0);
        cart.addItem("Banana", 0.5);

        cart.removeItem("Apple");

        assertEquals(1, cart.getItemCount());
    }

    @Test
    @DisplayName("Calculate total price")
    void testCalculateTotal() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Apple", 1.0);
        cart.addItem("Banana", 0.5);
        cart.addItem("Orange", 0.75);

        assertEquals(2.25, cart.calculateTotal(), 0.01);
    }


    @Test
    @DisplayName("Check empty shopping cart")
    void testEmptyCart() {
        ShoppingCart cart = new ShoppingCart();

        assertEquals(0, cart.getItemCount());
        assertEquals(0.0, cart.calculateTotal(), 0.01);
    }

    @Test
    @DisplayName("Remove nonexistent item")
    void testRemoveNonexistentItem() {
        ShoppingCart cart = new ShoppingCart();

        cart.addItem("Apple", 1.0);
        cart.removeItem("Banana");

        assertEquals(1, cart.getItemCount());
    }
}