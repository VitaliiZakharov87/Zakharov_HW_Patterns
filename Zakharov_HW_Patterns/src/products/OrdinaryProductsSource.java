package products;

import java.util.ArrayList;
import java.util.List;

public class OrdinaryProductsSource implements ProductsSource {

    protected List<Product> productList;
    protected List<String> categoryList;
    protected List<String> producerList;
    protected static ProductsSource productsSource;

    private OrdinaryProductsSource() {
        categoryList = List.of("Торты", "Конфеты", "Напитки");
        producerList = List.of("\"Вкуснотеево\"", "\"Пальчики оближешь\"");

        productList = new ArrayList<>();

        productList.add(new Cake(nextItem(), "Панчо", 700, "\"Вкуснотеево\"", 1.2, "Нежнейший торт с ананасом и грецким орехом"));
        productList.add(new Cake(nextItem(), "Зебра", 500, "\"Пальчики оближешь\"", 1.0, "Бисквитный торт с шоколадными прожилками"));
        productList.add(new Cake(nextItem(), "Шарлотка", 650, "\"Пальчики оближешь\"", 0.9, "Удовольствие с корицей и кусочками яблок"));

        productList.add(new Sweets(nextItem(), "Пчёлка", 300, "\"Пальчики оближешь\"", 30, "Жу-жу-жу, фруктовый мармелад"));
        productList.add(new Sweets(nextItem(), "Рафаэлло", 450, "\"Вкуснотеево\"", 20, "Воздушные шарики с кокосом и легким кремом"));
        productList.add(new Sweets(nextItem(), "Золотой степ", 450, "\"Вкуснотеево\"", 15, "Батончики с арахисом и мягкой карамелью"));

        productList.add(new Drink(nextItem(), "Добрый кола без сахара", 150, "\"Пальчики оближешь\"", 1.5, "Пш-пш... вкусно"));
        productList.add(new Drink(nextItem(), "Burn", 150, "\"Пальчики оближешь\"", 0.5, "Напиток богов"));
        productList.add(new Drink(nextItem(), "Дюшес", 150, "\"Вкуснотеево\"", 1.0, "Грушевый лимонад"));
    }

    public static ProductsSource getInstance() {
        if (productsSource == null) {
            productsSource = new OrdinaryProductsSource();
        }
        return productsSource;
    }

    public List<Product> getProducts() {
        return productList;
    }

    public List<String> getCategories() {
        return categoryList;
    }

    public List<String> getProducers() {
        return producerList;
    }

    public Product getProductByItem(int item) throws IllegalArgumentException {
        for (Product product : productList) {
            if (product.item == item) {
                return product;
            }
        }
        throw new IllegalArgumentException("Нет продукта с данным артикулом");
    }

    protected Integer item = 0;

    protected Integer nextItem() {
        return item++;
    }

    public void showAllProducts() {
        for (Product product : productList) {
            product.showProperties();
            System.out.println();
        }
    }
}
