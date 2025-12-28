import org.example.DiscountCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EquivalencePartitioningTest {

    DiscountCalculator calc = new DiscountCalculator();

    @Test
    void test_NormalSmall() {
        assertEquals(0, calc.calculateDiscount(30, 50));
    }

    @Test
    void test_SeniorSmall() {
        assertEquals(15, calc.calculateDiscount(70, 50));
    }

    @Test
    void test_NormalBig() {
        assertEquals(10, calc.calculateDiscount(30, 200));
    }

    @Test
    void test_SeniorBig() {
        assertEquals(20, calc.calculateDiscount(70, 200));
    }

    @Test
    void test_InvalidAge() {
        assertThrows(IllegalArgumentException.class, () -> calc.calculateDiscount(-1, 50));
    }

    @Test
    void test_InvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> calc.calculateDiscount(30, -200));
    }
}