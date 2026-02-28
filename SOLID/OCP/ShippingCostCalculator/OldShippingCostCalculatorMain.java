class ShippingCostCalculator {
    public double calculate(String shippingType, double weight) {
        if ("Standard".equals(shippingType)) {
            return weight * 1.5;
        } else if ("Express".equals(shippingType)) {
            return weight * 3.0;
        } else if ("Overnight".equals(shippingType)) {
            return weight * 5.0;
        } else if ("International".equals(shippingType)) {
            return weight * 10.0;
        }
        throw new IllegalArgumentException("Unknown shipping type: " + shippingType);
    }
}

// Usage
public class OldShippingCostCalculatorMain {
    public static void main(String[] args) {
        ShippingCostCalculator calculator = new ShippingCostCalculator();
        System.out.println("Standard: $" + calculator.calculate("Standard", 2.0));
        System.out.println("Express: $" + calculator.calculate("Express", 2.0));
    }
}

// TODO: Define a ShippingStrategy interface with a calculateCost(weight) method.
// TODO: Create concrete implementations for each shipping type.
// TODO: Refactor ShippingCostCalculator to accept a ShippingStrategy.