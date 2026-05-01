@FunctionalInterface
interface DiscountCalculator {
    double calculate(double price);
}

public class DiscountCalculatorDemo {
    public static void main(String[] args) {
        // ===== TODO 2 =====
        // Create a lambda that gives 10% discount.
        DiscountCalculator tenPercentDiscount = price -> price * 0.9;

        // ===== TODO 3 =====
        // Create a lambda that gives 25% discount.
        DiscountCalculator twentyFivePercentDiscount = price -> price * 0.75;

        double price = 100;

        // ===== TODO 4 =====
        // Print final price after 10% discount.
        System.out.println("Final price after 10% discount: " + tenPercentDiscount.calculate(price));

        // ===== TODO 5 =====
        // Print final price after 25% discount.
        System.out.println("Final price after 25% discount: " + twentyFivePercentDiscount.calculate(price));
    }
}