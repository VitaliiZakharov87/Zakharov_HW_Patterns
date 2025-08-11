package products;

import java.util.Objects;

public abstract class Product {
    protected int item;
    protected String name;
    protected String category;
    protected int price;
    protected String producer;
    protected String description;

    protected Product(int item, String name, int price, String producer, String description) {
        this.item = item;
        this.name = name;
        this.price = price;
        this.producer = producer;
        this.description = description;
    }

    public Integer getItem() {
        return item;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    public String getProducer() {
        return producer;
    }

    public String getDescription() {
        return description;
    }

    public void setPrice(int newPrice) {
        price = newPrice;
    }

    public void showProperties() {
        System.out.println("Артикул: " + item);
        System.out.println("Название: " + name);
        System.out.println("Категория: " + category);
        System.out.println("Цена: " + price + " рублей");
        System.out.println("Производитель: " + producer);
        System.out.println("Описание: " + description);
    }

    protected void showMainProperties() {
        System.out.println("Артикул: " + item);
        System.out.println("Название: " + name);
        System.out.println("Категория: " + category);
        System.out.println("Цена: " + price + " рублей");
        System.out.println("Производитель: " + producer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, category, producer, item, description);
    }

    @Override
    public String toString() {
        return name;
    }
}
