package products;

import java.util.Objects;

public class Cake extends Product {
    protected double weight;

    public Cake(int item, String name, int price, String producer, double weight, String description) {
        super(item, name, price, producer, description);
        this.category = "Торты";
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public void showProperties() {
        super.showMainProperties();
        System.out.println("Вес: " + weight + " кг");
        System.out.println("Описание: " + description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, category, producer, item, description, weight);
    }
}
