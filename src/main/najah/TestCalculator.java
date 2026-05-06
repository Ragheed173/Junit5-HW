package main.najah;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Execution(ExecutionMode.CONCURRENT)
class TestCalculator {
    Calculator calc;

    @BeforeAll
    static void beforeAll() {
        System.out.println("Before All Tests");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("After All Tests");
    }

    @BeforeEach
    void setup() {
        calc = new Calculator();
        System.out.println("Setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Test finished");
    }

    @Test
    @Order(1)
    @DisplayName("Addition Test")
    void testAdd() {
        assertEquals(5, calc.add(2,3));
        assertNotEquals(6, calc.add(2,3));
    }

    @Test
    @DisplayName("Addition with negative numbers")
    void testAddNegative() {
        assertEquals(-3, calc.add(-1, -2));
    }

    @Test
    @Order(2)
    @DisplayName("Divide valid numbers")
    void testDivideValid() {
        assertEquals(3, calc.divide(6,2));
        assertNotEquals(2, calc.divide(6,2));
    }

    @Test
    @Order(3)
    @DisplayName("Divide by zero")
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(5,0);
        });
    }

    @Test
    @Order(4)
    @Timeout(500)
    @DisplayName("Timeout test")
    void testTimeout() throws InterruptedException {
        Thread.sleep(100);
        calc.add(1,2);
    }

    @ParameterizedTest
    @CsvSource({
        "1,2,3",
        "2,3,5",
        "5,5,10"
    })
    @DisplayName("Parameterized addition test")
    void testAddParam(int a, int b, int expected) {
        assertEquals(expected, calc.add(a,b));
    }

    @Test
    @Disabled("This test will fail - fix by correcting expected value")
    void testFail() {
        assertEquals(10, calc.add(2,3));
    }
}