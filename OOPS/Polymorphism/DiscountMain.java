abstract class Discount {
    protected String label;

    public Discount(String label) {
        this.label = label;
    }

    abstract double apply(double price);

    public void describe(double originalPrice) {
        // TODO: call apply(originalPrice) and print:
        //   "label: $originalPrice -> $discountedPrice"
        // Hint: use String.format("%.2f", value) for formatting
        double discountedPrice = apply(originalPrice);

        System.out.println(
            label + ": $" +
            String.format("%.2f", originalPrice) +
            " -> $" +
            String.format("%.2f", discountedPrice)
        );
    }
}

class PercentageDiscount extends Discount {
    private double percentage;

    public PercentageDiscount(double percentage) {
        super(percentage + "% off");
        // TODO: initialize this.percentage
        this.percentage = percentage;
    }

    double apply(double price) {
        // TODO: return price * (1 - percentage / 100)
        return price * (1 - percentage / 100);
    }
}

class FlatDiscount extends Discount {
    private double amount;

    public FlatDiscount(double amount) {
        super("$" + amount + " off");
        // TODO: initialize this.amount
        this.amount = amount;
    }

    double apply(double price) {
        // TODO: return max(price - amount, 0)
        return Math.max(price - amount, 0);
    }
}

class BuyOneGetOneFree extends Discount {
    public BuyOneGetOneFree() {
        super("Buy 1 Get 1 Free");
    }

    double apply(double price) {
        // TODO: return price / 2
        return price/2;
    }
}

class OrderProcessor {
    public void processOrder(String itemName, double price, Discount discount) {
        // TODO: print "Item: itemName" then call discount.describe(price)
        System.out.println("Item: " + itemName);
        discount.describe(price);
        System.out.println();
    }
}

public class DiscountMain {
    public static void main(String[] args) {
        OrderProcessor processor = new OrderProcessor();

        processor.processOrder("Laptop", 999.99, new PercentageDiscount(20));
        processor.processOrder("Headphones", 49.99, new FlatDiscount(15));
        processor.processOrder("Keyboard", 79.98, new BuyOneGetOneFree());
    }
}