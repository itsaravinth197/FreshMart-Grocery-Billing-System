package grocery;

public class DiscountProduct extends Product {
    private double discountPercent;

    public DiscountProduct(int id, String name, Category category, double price, double discountPercent) {
        super(id, name, category, price);
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100.");
        }
        this.discountPercent = discountPercent;
    }

    public double getDiscountPercent() { return discountPercent; }

    public double getEffectivePrice() {
        return getPrice() * (1 - discountPercent / 100.0);
    }

    public void display() {
        System.out.printf("%-4d %-20s %-15s %10.2f (%g%% off)%n", getId(), getName(), getCategory(), getEffectivePrice(), discountPercent);
    }
}
