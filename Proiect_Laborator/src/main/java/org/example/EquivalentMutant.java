package org.example;

public class EquivalentMutant {

    public int calculateDiscount(int age, double amount) {
        if (age < 0 || amount < 0) {
            throw new IllegalArgumentException("Invalid input");
        }

        if (amount > 99 && age >= 61) { // here is the change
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


