import java.util.Vector;

public class OrderManager {
    private Vector<Order> orders;

    public OrderManager() {
        this.orders = new Vector<>();
    }

    public void addOrder(Order order) {
        if (order == null) {
            System.out.println("Error: Cannot add null order.");
            return;
        }

        if (findOrder(order.getOrderId()) != null) {
            System.out.println("Error: Order with ID " + order.getOrderId() + " already exists.");
            return;
        }

        orders.add(order);
    }

    public Order findOrder(String orderId) {
        if (orderId == null) {
            return null;
        }

        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    public Vector<Order> getOrdersByStatus(String status) {
        Vector<Order> result = new Vector<>();
        if (status == null) {
            return result;
        }

        for (Order order : orders) {
            if (status.equals(order.getOrderStatus())) {
                result.add(order);
            }
        }
        return result;
    }

    public Vector<Order> getOrdersByCustomer(String customerName) {
        Vector<Order> result = new Vector<>();
        if (customerName == null) {
            return result;
        }

        for (Order order : orders) {
            if (customerName.equals(order.getCustomerName())) {
                result.add(order);
            }
        }
        return result;
    }

    public double getTotalRevenue() {
        double total = 0.0;
        for (Order order : orders) {
            if ("Delivered".equals(order.getOrderStatus())) {
                total += order.calculateTotal();
            }
        }
        return total;
    }

    public void cancelOrder(String orderId) {
        Order order = findOrder(orderId);
        if (order == null) {
            System.out.println("Error: Order with ID " + orderId + " not found.");
            return;
        }

        order.updateStatus("Cancelled");
        System.out.println("Order " + orderId + " has been cancelled.");
    }

    public void printAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("ALL ORDERS");
        System.out.println("=".repeat(80));

        for (Order order : orders) {
            order.printOrder();
            System.out.println();
        }
    }

    public Vector<Order> getPendingOrders() {
        return getOrdersByStatus("Pending");
    }

    public int getOrderCount() {
        return orders.size();
    }
}