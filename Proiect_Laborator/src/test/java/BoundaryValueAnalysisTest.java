import org.example.DiscountCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoundaryValueAnalysisTest {

    DiscountCalculator calc = new DiscountCalculator();

    @Test
    void test_BoundaryAge60() {
        assertEquals(0, calc.calculateDiscount(60, 99.9));
    }

    @Test
    void test_BoundaryAge61() {
        assertEquals(15, calc.calculateDiscount(61, 99.9));
    }

    @Test
    void test_BoundaryAmount100() {
        assertEquals(10, calc.calculateDiscount(60, 100.0));
    }

    @Test
    void test_BoundaryBoth() {
        assertEquals(20, calc.calculateDiscount(61, 100.0));
    }
}