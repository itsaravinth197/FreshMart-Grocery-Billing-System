package grocery;

public class BillGenerator {
    public void generateBill(Basket basket) {
        if (basket.isEmpty()) {
            System.out.println("Cannot generate a bill because the basket is empty.");
            return;
        }
        double subtotal = 0;
        System.out.println("\n================ FRESH MART BILL ================");
        System.out.printf("%-20s %10s %12s%n", "Item", "Quantity", "Amount (Rs.)");
        for (BasketItem item : basket.getItems()) {
            double amount = item.calculateAmount();
            subtotal += amount;
            System.out.printf("%-20s %10.2f %12.2f%n", item.getProduct().getName(), item.getQuantity(), amount);
        }
        double gst = subtotal * 0.05;
        System.out.println("-------------------------------------------------");
        System.out.printf("%-32s Rs. %10.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-32s Rs. %10.2f%n", "GST (5%):", gst);
        System.out.printf("%-32s Rs. %10.2f%n", "TOTAL:", subtotal + gst);
        System.out.println("=================================================");
        System.out.println("Thank you for shopping at Fresh Mart!");
    }
}
