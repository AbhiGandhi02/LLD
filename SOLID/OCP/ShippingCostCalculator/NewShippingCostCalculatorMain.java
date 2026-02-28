class ShippingCostCalculator {
    ShippingStrategy shippingStrategy;
    public ShippingCostCalculator(ShippingStrategy shippingStrategy){
        this.shippingStrategy = shippingStrategy;
    }
    public double calculate(double weight) {
        return shippingStrategy.calculateCost(weight);
    }
}

// Usage
public class NewShippingCostCalculatorMain {
    public static void main(String[] args) {
        double weight = 2.0;

        ShippingCostCalculator standard = new ShippingCostCalculator(new StandardShipping());
        ShippingCostCalculator express = new ShippingCostCalculator(new ExpressShipping());
        ShippingCostCalculator overnight = new ShippingCostCalculator(new OvernightShipping());
        ShippingCostCalculator international = new ShippingCostCalculator(new InternationalShipping());

        System.out.println("Standard: $" + standard.calculate(weight));
        System.out.println("Express: $" + express.calculate(weight));
        System.out.println("Overnight: $" + overnight.calculate(weight));
        System.out.println("International: $" + international.calculate(weight));
    }
}

// TODO: Define a ShippingStrategy interface with a calculateCost(weight) method.
interface ShippingStrategy{
    double calculateCost(double weight);
}
// TODO: Create concrete implementations for each shipping type.
class StandardShipping implements ShippingStrategy{
    @Override
    public double calculateCost(double weight){
        return weight * 1.5;
    }
}

class ExpressShipping implements ShippingStrategy{
    @Override
    public double calculateCost(double weight){
        return weight * 3.0;
    }
}

class OvernightShipping implements ShippingStrategy{
    @Override
    public double calculateCost(double weight){
        return weight * 5.0;
    }
}

class InternationalShipping implements ShippingStrategy{
    @Override
    public double calculateCost(double weight){
        return weight * 10.0;
    }
}
// TODO: Refactor ShippingCostCalculator to accept a ShippingStrategy.