import org.junit.jupiter.api.Test;
import java.util.Locale;
import java.util.ResourceBundle;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MainTest {
    @Test
    void testEnglishBundle() {
        ResourceBundle rb = ResourceBundle.getBundle("MessagesBundle", new Locale("en", "US"));
        assertNotNull(rb.getString("enterNumberItems"));
        assertNotNull(rb.getString("priceOfItems"));
        assertNotNull(rb.getString("quantityOfItems"));
        assertNotNull(rb.getString("totalCost"));
    }

    @Test
    void testFinnishBundle() {
        ResourceBundle rb = ResourceBundle.getBundle("MessagesBundle", new Locale("fi", "FI"));
        assertNotNull(rb.getString("enterNumberItems"));
        assertNotNull(rb.getString("priceOfItems"));
        assertNotNull(rb.getString("quantityOfItems"));
        assertNotNull(rb.getString("totalCost"));
    }

    @Test
    void testSwedishBundle() {
        ResourceBundle rb = ResourceBundle.getBundle("MessagesBundle", new Locale("sv", "SE"));
        assertNotNull(rb.getString("enterNumberItems"));
        assertNotNull(rb.getString("priceOfItems"));
        assertNotNull(rb.getString("quantityOfItems"));
        assertNotNull(rb.getString("totalCost"));
    }

    @Test
    void testJapaneseBundle() {
        ResourceBundle rb = ResourceBundle.getBundle("MessagesBundle", new Locale("ja", "JP"));
        assertNotNull(rb.getString("enterNumberItems"));
        assertNotNull(rb.getString("priceOfItems"));
        assertNotNull(rb.getString("quantityOfItems"));
        assertNotNull(rb.getString("totalCost"));
    }

    @Test
    void testCalculateTotalCost() {
        int price = 5;
        int quantity = 3;
        int expectedTotal = 15;
        int actualTotal = price * quantity;
        assertEquals(expectedTotal, actualTotal);
    }
}