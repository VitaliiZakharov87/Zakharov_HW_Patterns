package payments;

import products.*;

import java.util.HashMap;

public class Basket {
    private HashMap<Product, Integer> productsMap;

    public Basket() {
        productsMap = new HashMap<>();
    }

    public void addProduct(Product product) {
        productsMap.put(product, productsMap.getOrDefault(product, 0) + 1);
    }

    public void removeProduct(Product product) throws IllegalArgumentException {
        if (productsMap.containsKey(product)) {
            if (productsMap.get(product) > 1) {
                productsMap.replace(product, productsMap.get(product) - 1);
            } else {
                productsMap.remove(product);
            }
        } else {
            throw new IllegalArgumentException("Корзина не содержит данного продукта");
        }
    }

    public HashMap<Product, Integer> getProductsMap() {
        return productsMap;
    }

    public void clearBasket() {
        productsMap.clear();
    }

    public int totalSum() {
        int sum = 0;
        for (HashMap.Entry<Product, Integer> entry : productsMap.entrySet()) {
            sum += entry.getKey().getPrice() * entry.getValue();
        }
        return sum;
    }

    public void showBasket() {
        System.out.println("Артикул Товар Количество");
        for (HashMap.Entry<Product, Integer> entry : productsMap.entrySet()) {
            System.out.println(entry.getKey().getItem() + " " + entry.getKey().getName() + " " + entry.getValue() + " шт.");
        }
        System.out.println("Общая сумма: " + totalSum());
    }

    public Basket clone() {
        Basket basket1 = new Basket();
        basket1.productsMap = (HashMap<Product, Integer>) productsMap.clone();
        return basket1;
    }
}