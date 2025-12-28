package org.example;

public class NonEquivalentMutantKill {

    // THE TEST:
    //    @Test
    //    void test_SeniorSmall() {
    //        assertEquals(15, calc.calculateDiscount(70, 50));
    //    }

    public int calculateDiscount(int age, double amount) {
        if (age < 0 || amount < 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        if (age > 60 && amount >= 100) {
            return 20;
        } else if (age > 60) {
            return 10; // this is the change, mutant is killed
        } else if (amount >= 100) {
            return 10;
        } else {
            return 0;
        }
    }
}
