package products;

import java.util.Objects;

public class Sweets extends Product {
    protected int number;

    public Sweets(int item, String name, int price, String producer, int number, String description) {
        super(item, name, price, producer, description);
        this.category = "Конфеты";
        this.number = number;
    }

    public Integer getNumber() {
        return number;
    }

    @Override
    public void showProperties() {
        super.showMainProperties();
        System.out.println("Количество штук в упаковке: " + number);
        System.out.println("Описание: " + description);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, category, producer, item, description, number);
    }
}
