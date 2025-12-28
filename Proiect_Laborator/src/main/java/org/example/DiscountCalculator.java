package org.example;

public class DiscountCalculator {

    public int calculateDiscount(int age, double amount) {
        if (age < 0 || amount < 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        if (age > 60 && amount >= 100) {
            return 20;
        } else if (age > 60) {
            return 15;
        } else if (amount >= 100) {
            return 10;
        } else {
            return 0;
        }
    }
}
