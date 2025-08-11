package products;

import java.util.Objects;

public class Drink extends Product {
    protected double volume;

    protected Drink(int item, String name, int price, String producer, double volume, String description) {
        super(item, name, price, producer, description);
        this.category = "Напитки";
        this.volume = volume;
    }

    public double getVolume() {
        return volume;
    }

    @Override
    public void showProperties() {
        super.showMainProperties();
        System.out.println("Объем: " + volume + " л");
        System.out.println("Описание: " + description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, category, producer, item, description, volume);
    }
}
