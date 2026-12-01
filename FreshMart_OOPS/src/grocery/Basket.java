package grocery;

import java.util.ArrayList;
import java.util.List;

public class Basket {
    private List<BasketItem> items = new ArrayList<>();

    public void addItem(Product product, int quantity) throws InvalidQuantityException {
        items.add(new BasketItem(product, quantity));
    }

    public void addItem(Product product, double quantity) throws InvalidQuantityException {
        items.add(new BasketItem(product, quantity));
    }

    public List<BasketItem> getItems() { return items; }
    public boolean isEmpty() { return items.isEmpty(); }

    public void display() {
        if (items.isEmpty()) {
            System.out.println("Basket is empty.");
            return;
        }
        System.out.println("\n---------------- YOUR BASKET ----------------");
        System.out.printf("%-20s %10s %12s%n", "Product", "Quantity", "Amount (Rs.)");
        for (BasketItem item : items) {
            System.out.printf("%-20s %10.2f %12.2f%n", item.getProduct().getName(), item.getQuantity(), item.calculateAmount());
        }
    }

    public void clear() { items.clear(); }
}
