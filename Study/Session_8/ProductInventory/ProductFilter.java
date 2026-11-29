package Study.Session_8.ProductInventory;

@FunctionalInterface
public interface ProductFilter {
    boolean test(Product product);
}
