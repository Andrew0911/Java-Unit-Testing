import org.example.DiscountCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CauseEffectGraphingTest {

    DiscountCalculator calc = new DiscountCalculator();

    @Test
    void test_FalseFalse() { assertEquals(0, calc.calculateDiscount(25, 50)); }

    @Test
    void test_TrueFalse() {
        assertEquals(15, calc.calculateDiscount(65, 50));
    }

    @Test
    void test_FalseTrue() {
        assertEquals(10, calc.calculateDiscount(25, 150));
    }

    @Test
    void test_TrueTrue() {
        assertEquals(20, calc.calculateDiscount(65, 150));
    }
}