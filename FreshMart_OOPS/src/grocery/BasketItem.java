package grocery;

public class BasketItem implements Billable {
    private Product product;
    private double quantity;

    public BasketItem(Product product, int quantity) throws InvalidQuantityException {
        this(product, (double) quantity);
    }

    public BasketItem(Product product, double quantity) throws InvalidQuantityException {
        if (product == null) throw new IllegalArgumentException("Product cannot be null.");
        if (quantity <= 0) throw new InvalidQuantityException("Quantity must be greater than zero.");
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public double getQuantity() { return quantity; }
    public double calculateAmount() { return product.getEffectivePrice() * quantity; }
}
