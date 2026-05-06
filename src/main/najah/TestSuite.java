package main.najah;
import org.junit.platform.suite.api.*;

@Suite
@SelectClasses({
    TestCalculator.class,
    TestProduct.class,
    TestUserService.class,
    TestRecipeBook.class
})
class TestSuite {
}