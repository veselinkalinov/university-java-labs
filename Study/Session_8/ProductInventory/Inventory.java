package Study.Session_8.ProductInventory;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Inventory {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> filter(ProductFilter filter) {
        List<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (filter.test(product)) {
                result.add(product);
            }
        }

        return result;
    }

    public void sort(Comparator<Product> comparator) {
        products.sort(comparator);
    }

    public void printProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

}
