package grocery;

import java.util.ArrayList;
import java.util.List;

public class GroceryService {
    private List<Product> products = new ArrayList<>();
    private int nextId = 12;
    private double[] soldByCategory = new double[Category.values().length];

    public GroceryService() {
        products.add(new Product(1, "Tomato", Category.VEGETABLES, 40));
        products.add(new Product(2, "Potato", Category.VEGETABLES, 30));
        products.add(new Product(3, "Onion", Category.VEGETABLES, 35));
        products.add(new Product(4, "Apple", Category.FRUITS, 120));
        products.add(new Product(5, "Banana", Category.FRUITS, 60));
        products.add(new Product(6, "Milk", Category.DAIRY, 55));
        products.add(new Product(7, "Paneer", Category.DAIRY, 320));
        products.add(new Product(8, "Basmati Rice", Category.GRAINS, 95));
        products.add(new Product(9, "Wheat Flour", Category.GRAINS, 45));
        products.add(new Product(10, "Potato Chips", Category.SNACKS, 250));
        products.add(new Product(11, "Orange Juice", Category.BEVERAGES, 110));
    }

    public List<Product> getProducts() { return products; }

    public Product findProduct(int id) throws ProductNotFoundException {
        for (Product product : products) if (product.getId() == id) return product;
        throw new ProductNotFoundException("No product found with ID " + id + ".");
    }

    public void addProduct(String name, Category category, double price) {
        addProduct(name, category, price, 0);
    }

    public void addProduct(String name, Category category, double price, double discountPercent) {
        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) throw new IllegalArgumentException("A product named '" + name + "' already exists.");
        }
        if (price <= 0) throw new IllegalArgumentException("Price must be greater than zero.");
        if (discountPercent < 0 || discountPercent > 100) throw new IllegalArgumentException("Discount must be between 0 and 100.");
        Product product;
        if (discountPercent > 0) {
            product = new DiscountProduct(nextId++, name, category, price, discountPercent);
        } else {
            product = new Product(nextId++, name, category, price);
        }
        products.add(product);
        System.out.println("Product added successfully.");
    }

    public void updatePrice(int id, double price) throws ProductNotFoundException {
        findProduct(id).setPrice(price);
        System.out.println("Product price updated successfully.");
    }

    public void removeProduct(int id) throws ProductNotFoundException {
        Product product = findProduct(id);
        products.remove(product);
        System.out.println("Product removed successfully.");
    }

    public void recordSale(Basket basket) {
        for (BasketItem item : basket.getItems()) {
            int index = item.getProduct().getCategory().ordinal();
            soldByCategory[index] += item.getQuantity();
        }
    }

    public void showSalesReport() {
        System.out.println("\n===== SALES REPORT: ITEMS SOLD PER CATEGORY =====");
        for (Category category : Category.values()) {
            System.out.printf("%-15s %.2f%n", category, soldByCategory[category.ordinal()]);
        }
    }
}
