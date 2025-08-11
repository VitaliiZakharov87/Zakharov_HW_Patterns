package products;

import java.util.List;

public interface ProductsSource {
    public static ProductsSource getInstance() {
        return null;
    }

    public List<Product> getProducts();

    public List<String> getCategories();

    public List<String> getProducers();

    public Product getProductByItem(int item);

    public void showAllProducts();
}
