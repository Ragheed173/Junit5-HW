package main.najah;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

class TestProduct {

    @Test
    @DisplayName("Valid product test")
    void testValidProduct() {
        Product p = new Product("item", 10);
        assertEquals(10, p.getPrice());
        assertNotEquals(5, p.getPrice());
    }

    @Test
    @DisplayName("Invalid product test (negative price)")
    void testInvalidProduct() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("bad", -5);
        });
    }

    @ParameterizedTest
    @CsvSource({
        "10",
        "50",
        "100"
    })
    @DisplayName("Parameterized product price test")
    void testProductPrices(int price) {
        Product p = new Product("item", price);
        assertEquals(price, p.getPrice());
    }

    @Test
    @Timeout(500)
    @DisplayName("Timeout test for product")
    void testTimeout() throws InterruptedException {
        Thread.sleep(100);
        Product p = new Product("fast", 20);
        assertEquals(20, p.getPrice());
    }
}