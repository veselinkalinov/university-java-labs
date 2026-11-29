package Study.Session_8.ProductInventory;

import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        inventory.addProduct(new Product(101, "Laptop", 1500.00, 3));
        inventory.addProduct(new Product(102, "Mouse", 50.00, 0));
        inventory.addProduct(new Product(103, "Keyboard", 120.00, 8));
        inventory.addProduct(new Product(104, "Monitor", 350.00, 5));
        inventory.addProduct(new Product(105, "Headphones", 120.00, 2));

        // Filter available products
        List<Product> availableProducts = inventory.filter(
                product -> product.getQuantity() > 0);

        System.out.println("Available products:");

        for (Product product : availableProducts) {
            System.out.println(product);
        }

        // Filter products by price
        List<Product> affordableProducts = inventory.filter(
                product -> product.getPrice() <= 150);

        System.out.println("\nAffordable products:");

        for (Product product : affordableProducts) {
            System.out.println(product);
        }

        // Sort by price, then by name
        Comparator<Product> comparator = Comparator
                .comparingDouble(Product::getPrice)
                .thenComparing(Product::getName);

        inventory.sort(comparator);

        System.out.println("\nSorted products:");

        inventory.printProducts();
    }
}
