import java.util.Vector;

public class Order {
    private String orderId;
    private String customerName;
    private String orderDate;
    private Vector<OrderItem> items;
    private String orderStatus;

    public Order(String orderId, String customerName, String orderDate) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.items = new Vector<>();
        this.orderStatus = "Pending";
    }

    public void addItem(OrderItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public boolean removeItem(String productId) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getProductId().equals(productId)) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public OrderItem findItem(String productId) {
        for (OrderItem item : items) {
            if (item.getProductId().equals(productId)) {
                return item;
            }
        }
        return null;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getTotalItems() {
        int total = 0;
        for (OrderItem item : items) {
            total += item.getQuantity();
        }
        return total;
    }

    public void updateStatus(String newStatus) {
        if (newStatus != null && !newStatus.trim().isEmpty()) {
            this.orderStatus = newStatus;
        }
    }

    public Vector<OrderItem> getItems() {
        Vector<OrderItem> copy = new Vector<>();
        copy.addAll(items);
        return copy;
    }

    public void printOrder() {
        System.out.println("=".repeat(60));
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Date: " + orderDate);
        System.out.println("Status: " + orderStatus);
        System.out.println("-".repeat(60));
        System.out.printf("%-15s %-20s %-10s %-12s %-12s%n", "Product ID", "Product Name", "Quantity", "Unit Price", "Subtotal");
        System.out.println("-".repeat(60));

        for (OrderItem item : items) {
            System.out.printf("%-15s %-20s %-10d $%-11.2f $%-11.2f%n",
                    item.getProductId(), item.getProductName(),
                    item.getQuantity(), item.getUnitPrice(), item.getSubtotal());
        }

        System.out.println("-".repeat(60));
        System.out.printf("Total Items: %d%n", getTotalItems());
        System.out.printf("Order Total: $%.2f%n", calculateTotal());
        System.out.println("=".repeat(60));
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }
}