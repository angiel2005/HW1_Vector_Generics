import java.util.Scanner;
import java.util.Vector;

public class InventorySystemMain {
    private ProductInventory inventory;
    private OrderManager orderManager;

    public InventorySystemMain() {
        this.inventory = new ProductInventory();
        this.orderManager = new OrderManager();
    }

    public static void main(String[] args) {
        InventorySystemMain system = new InventorySystemMain();
        system.initializeSampleData();
    }

    private void initializeSampleData() {
        System.out.println("Initializing system with sample data...\n");

        inventory.addProduct(new Product("P001", "Laptop", "Electronics", 999.99, 10, "TechCorp"));
        inventory.addProduct(new Product("P002", "T-Shirt", "Clothing", 19.99, 50, "FashionInc"));
        inventory.addProduct(new Product("P003", "Mouse", "Electronics", 29.99, 5, "TechCorp"));
        inventory.addProduct(new Product("P004", "Jeans", "Clothing", 49.99, 30, "FashionInc"));
        inventory.addProduct(new Product("P005", "Keyboard", "Electronics", 79.99, 15, "TechCorp"));
        inventory.addProduct(new Product("P006", "Apple", "Food", 1.99, 100, "FreshFarm"));

        Order order1 = new Order("O001", "Alice", "2024-01-15");
        order1.addItem(new OrderItem("P001", "Laptop", 1, 999.99));
        order1.addItem(new OrderItem("P003", "Mouse", 2, 29.99));
        order1.updateStatus("Delivered");
        orderManager.addOrder(order1);

        Order order2 = new Order("O002", "Bob", "2024-01-16");
        order2.addItem(new OrderItem("P002", "T-Shirt", 3, 19.99));
        order2.updateStatus("Processing");
        orderManager.addOrder(order2);

        System.out.println("Sample data loaded successfully!\n");
    }
}