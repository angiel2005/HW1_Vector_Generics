import java.util.Enumeration;
import java.util.Vector;

public class ProductInventory {
    private Vector<Product> products;

    public ProductInventory() {
        this.products = new Vector<>();
    }

    public ProductInventory(int initialCapacity) {
        this.products = new Vector<>(initialCapacity);
    }

    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Error: Cannot add null product.");
            return;
        }

        if (findProduct(product.getProductId()) != null) {
            System.out.println("Error: Product with ID " + product.getProductId() + " already exists.");
            return;
        }

        products.add(product);
    }

    public boolean removeProduct(String productId) {
        if (productId == null) {
            return false;
        }

        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getProductId().equals(productId)) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public Product findProduct(String productId) {
        if (productId == null) {
            return null;
        }

        for (Product product : products) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }

    public Vector<Product> getProductsByCategory(String category) {
        Vector<Product> result = new Vector<>();
        if (category == null) {
            return result;
        }

        for (Product product : products) {
            if (category.equals(product.getCategory())) {
                result.add(product);
            }
        }
        return result;
    }

    public Vector<Product> getLowStockProducts(int threshold) {
        Vector<Product> result = new Vector<>();
        for (Product product : products) {
            if (product.getQuantityInStock() < threshold) {
                result.add(product);
            }
        }
        return result;
    }

    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Product product : products) {
            total += product.getPrice() * product.getQuantityInStock();
        }
        return total;
    }

    public void updateStock(String productId, int quantityChange) {
        Product product = findProduct(productId);
        if (product == null) {
            System.out.println("Error: Product with ID " + productId + " not found.");
            return;
        }

        int newQuantity = product.getQuantityInStock() + quantityChange;
        if (newQuantity < 0) {
            System.out.println("Warning: Stock cannot go below 0. Setting to 0.");
            newQuantity = 0;
        }

        product.setQuantityInStock(newQuantity);
    }

    public void printAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }

        System.out.println("\n" + "=".repeat(100));
        System.out.printf("%-12s %-20s %-15s %-12s %-10s %-20s%n", "Product ID", "Name", "Category", "Price", "Stock", "Supplier");
        System.out.println("-".repeat(100));

        for (Product product : products) {
            System.out.printf("%-12s %-20s %-15s $%-11.2f %-10d %-20s%n", product.getProductId(), product.getName(), product.getCategory(), product.getPrice(), product.getQuantityInStock(), product.getSupplier());
        }

        System.out.println("=".repeat(100));
    }

    public int getTotalProducts() {
        return products.size();
    }

    public void printCapacityInfo() {
        System.out.println("\nVector Capacity Information:");
        System.out.println("Current Size: " + products.size());
        System.out.println("Current Capacity: " + products.capacity());
        System.out.println("Capacity Utilization: " + String.format("%.2f%%", (products.size() * 100.0 / products.capacity())));
    }

    public void optimizeCapacity() {
        products.trimToSize();
        System.out.println("Capacity optimized. New capacity: " + products.capacity());
    }

    public void ensureCapacity(int minCapacity) {
        products.ensureCapacity(minCapacity);
        System.out.println("Capacity ensured to be at least: " + minCapacity);
    }

    public void printCapacityReport() {
        int size = products.size();
        int capacity = products.capacity();
        double utilization = capacity > 0 ? (size * 100.0 / capacity) : 0.0;
        int remaining = capacity - size;

        System.out.println("\n" + "=".repeat(50));
        System.out.println("Capacity Report");
        System.out.println("-".repeat(50));
        System.out.println("Current Size: " + size);
        System.out.println("Current Capacity: " + capacity);
        System.out.printf("Capacity Utilization: %.2f%%%n", utilization);
        System.out.println("Elements before resize: " + remaining);
        System.out.println("=".repeat(50));
    }

    public void printProductsUsingEnumeration() {
        System.out.println("\nPrinting products using Enumeration (legacy method):");
        Enumeration<Product> enumeration = products.elements();

        int index = 1;
        while (enumeration.hasMoreElements()) {
            Product product = enumeration.nextElement();
            System.out.println(index + ". " + product);
            index++;
        }
    }
}