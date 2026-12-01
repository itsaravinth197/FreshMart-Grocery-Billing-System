package grocery;

import java.util.Scanner;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static GroceryService service = new GroceryService();
    private static BillGenerator billGenerator = new BillGenerator();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("\n=======================================");
            System.out.println("   FRESH MART - GROCERY BILLING SYSTEM");
            System.out.println("=======================================");
            System.out.println("1. Admin login");
            System.out.println("2. Consumer");
            System.out.println("3. Exit");
            int choice = readInt("Enter your choice (1-3): ");
            switch (choice) {
                case 1: adminMenu(); break;
                case 2: consumerMenu(); break;
                case 3: running = false; System.out.println("Thank you. Goodbye!"); break;
                default: System.out.println("Please enter a number between 1 and 3.");
            }
        }
    }

    private static void adminMenu() {
        System.out.print("Enter admin password: ");
        if (!input.nextLine().equals("admin123")) {
            System.out.println("Wrong password.");
            return;
        }
        boolean back = false;
        while (!back) {
            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. Add a product\n2. Update a product price\n3. Remove a product\n4. View all products\n5. View sales report (items sold per category)\n6. Back to main menu");
            int choice = readInt("Enter your choice (1-6): ");
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter product name: "); String name = input.nextLine().trim();
                        Category category = chooseCategory();
                        double price = readDouble("Enter price per kg (Rs.): ");
                        if (price <= 0) throw new IllegalArgumentException("Price must be greater than zero.");
                        System.out.print("Apply a discount? (y/n): ");
                        String discountChoice = input.nextLine().trim();
                        double discount = 0;
                        if (discountChoice.equalsIgnoreCase("y")) discount = readDouble("Enter discount percentage (0-100): ");
                        service.addProduct(name, category, price, discount); break;
                    case 2:
                        showProducts(); int updateId = readInt("Enter product id to update: ");
                        double newPrice = readDouble("Enter new price (Rs.): ");
                        if (newPrice <= 0) throw new IllegalArgumentException("Price must be greater than zero.");
                        service.updatePrice(updateId, newPrice); break;
                    case 3:
                        showProducts(); int removeId = readInt("Enter product id to remove: ");
                        Product product = service.findProduct(removeId);
                        System.out.print("Remove '" + product.getName() + "'? (y/n): ");
                        if (input.nextLine().trim().equalsIgnoreCase("y")) service.removeProduct(removeId);
                        else System.out.println("Cancelled."); break;
                    case 4: showProducts(); break;
                    case 5: service.showSalesReport(); break;
                    case 6: back = true; break;
                    default: System.out.println("Please enter a number between 1 and 6.");
                }
            } catch (Exception e) { System.out.println("  Error: " + e.getMessage()); }
        }
    }

    private static void consumerMenu() {
        Basket basket = new Basket();
        boolean back = false;
        while (!back) {
            System.out.println("\n===== CONSUMER MENU =====");
            System.out.println("1. View products\n2. Add item to basket\n3. View basket\n4. Remove all items from basket\n5. Confirm order and generate bill\n6. Back to main menu");
            int choice = readInt("Enter your choice (1-6): ");
            try {
                switch (choice) {
                    case 1: showProducts(); break;
                    case 2:
                        showProducts(); int id = readInt("Enter product id: ");
                        Product product = service.findProduct(id);
                        double quantity = readDouble("Enter quantity (kg/units): ");
                        basket.addItem(product, quantity);
                        System.out.println("Added to basket."); break;
                    case 3: basket.display(); break;
                    case 4: basket.clear(); System.out.println("Basket cleared."); break;
                    case 5:
                        if (!basket.isEmpty()) { billGenerator.generateBill(basket); service.recordSale(basket); basket.clear(); }
                        else System.out.println("Your basket is empty.");
                        break;
                    case 6: back = true; break;
                    default: System.out.println("Please enter a number between 1 and 6.");
                }
            } catch (InvalidQuantityException e) { System.out.println("Invalid quantity: " + e.getMessage()); }
              catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        }
    }

    private static Category chooseCategory() {
        Category[] categories = Category.values();
        System.out.println("Categories:");
        for (int i = 0; i < categories.length; i++) System.out.println("  " + (i + 1) + ". " + categories[i]);
        while (true) {
            int choice = readInt("Choose category (1-" + categories.length + "): ");
            if (choice >= 1 && choice <= categories.length) return categories[choice - 1];
            System.out.println("  Please enter a number between 1 and " + categories.length + ".");
        }
    }

    private static void showProducts() {
        System.out.println("\n-------------------------------------------------------");
        System.out.printf("%-4s %-20s %-15s %10s%n", "ID", "Name", "Category", "Price/kg");
        System.out.println("-------------------------------------------------------");
        for (Product product : service.getProducts()) product.display();
        System.out.println("-------------------------------------------------------");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { int value = Integer.parseInt(input.nextLine().trim()); return value; }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(input.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
        }
    }
}
