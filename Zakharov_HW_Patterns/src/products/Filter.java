package products;

public class Filter {
    protected ProductsSource productsSource;

    public Filter(ProductsSource productsSource) {
        this.productsSource = productsSource;
    }

    public void showFilterCategory(String category) {
        for (Product product : productsSource.getProducts()) {
            if (product.getCategory().equals(category)) product.showProperties();
            System.out.println();
        }
        System.out.println();
    }

    public void showFilterProducer(String producer) {
        for (Product product : productsSource.getProducts()) {
            if (product.getProducer().equals(producer)) product.showProperties();
            System.out.println();
        }
        System.out.println();
    }

    public void showFilterPrice(int minPrice, int maxPrice) {
        for (Product product : productsSource.getProducts()) {
            if (product.getPrice() >= minPrice && product.getPrice() <= maxPrice) product.showProperties();
            System.out.println();
        }
        System.out.println();
    }
}
