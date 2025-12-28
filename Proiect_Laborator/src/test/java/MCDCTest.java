import org.example.DiscountCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MCDCTest {

    DiscountCalculator calc = new DiscountCalculator();

    @Test
    void testInvalidAge_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculateDiscount(-1, 50);
        });
    }

    @Test
    void testInvalidAmount_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            calc.calculateDiscount(30, -1);
        });
    }

    @Test
    void testSeniorAndHighAmount_ShouldReturn20() {
        assertEquals(20, calc.calculateDiscount(65, 150));
    }

    @Test
    void testRegularAgeAndHighAmount_ShouldReturn10() {
        assertEquals(10, calc.calculateDiscount(30, 150));
    }

    @Test
    void testSeniorAndLowAmount_ShouldReturn15() {
        assertEquals(15, calc.calculateDiscount(65, 50));
    }

    @Test
    void testRegularAgeAndLowAmount_ShouldReturn0() {
        assertEquals(0, calc.calculateDiscount(30, 50));
    }
}