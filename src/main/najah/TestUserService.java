package main.najah;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

class TestUserService {
    UserService us;

    @BeforeEach
    void setup() {
        us = new UserService();
    }

    @Test
    @DisplayName("Valid user test")
    void testValidUser() {
        assertTrue(us.isValidUser("admin"));
        assertTrue(us.isValidUser("unknown")); // ✅ صح
    }

    @Test
    @DisplayName("Invalid user test (empty and null)")
    void testInvalidUser() {
        assertFalse(us.isValidUser(""));
        assertFalse(us.isValidUser(null));
    }

    @ParameterizedTest
    @CsvSource({
        "admin,true",
        "user,true",
        "guest,true",
        "'',false"
    })
    @DisplayName("Parameterized user test")
    void testUsers(String input, boolean expected) {
        assertEquals(expected, us.isValidUser(input));
    }

    @Test
    @Timeout(500)
    @DisplayName("Timeout test")
    void testTimeout() throws InterruptedException {
        Thread.sleep(100);
        assertTrue(us.isValidUser("admin"));
    }
}