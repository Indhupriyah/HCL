// Day 34 - Example code for coverage practice

class DiscountCalculator {
    double calculateDiscount(double amount, boolean premiumMember) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (premiumMember) {
            return amount * 0.20;
        }

        if (amount >= 1000) {
            return amount * 0.10;
        }

        return 0.0;
    }
}

// Suggested JUnit tests to add in DiscountCalculatorTest.java:
// 1. Negative amount -> IllegalArgumentException
// 2. Premium member -> 20% discount
// 3. Non-premium member with amount >= 1000 -> 10% discount
// 4. Non-premium member with amount < 1000 -> no discount
//
// These cases exercise the main decision branches and provide a useful
// starting point for interpreting JaCoCo line and branch coverage.
