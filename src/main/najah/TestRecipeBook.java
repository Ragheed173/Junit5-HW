package main.najah;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

class TestRecipeBook {
    RecipeBook rb;

    @BeforeEach
    void setup() {
        rb = new RecipeBook();
    }

    @Test
    @DisplayName("Add recipe and check existence")
    void testAddRecipe() {
        rb.addRecipe("Pizza");
        assertTrue(rb.contains("Pizza"));
        assertFalse(rb.contains("Burger"));
    }

    @Test
    @DisplayName("Recipe not found test")
    void testNotFound() {
        assertFalse(rb.contains("Burger"));
    }

    @Test
    @DisplayName("Invalid recipe (null)")
    void testInvalidRecipe() {
        assertThrows(IllegalArgumentException.class, () -> {
            rb.addRecipe(null);
        });
    }

    @ParameterizedTest
    @CsvSource({
        "Pasta",
        "Burger",
        "Salad"
    })
    @DisplayName("Parameterized recipe test")
    void testMultipleRecipes(String recipe) {
        rb.addRecipe(recipe);
        assertTrue(rb.contains(recipe));
    }

    @Test
    @Timeout(500)
    @DisplayName("Timeout test")
    void testTimeout() throws InterruptedException {
        Thread.sleep(100);
        rb.addRecipe("Fast");
        assertTrue(rb.contains("Fast"));
    }
}