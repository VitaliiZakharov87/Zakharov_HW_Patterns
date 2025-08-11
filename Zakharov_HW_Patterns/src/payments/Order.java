package payments;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    protected Basket basket;
    protected String status;
    protected LocalDateTime orderTime;
    protected Integer number;

    public Order(Basket basketClone) throws IllegalStateException {
        if (basketClone.getProductsMap().isEmpty()) throw new IllegalStateException("Корзина пуста");
        this.basket = basketClone;
        this.status = "Создан";
        this.orderTime = LocalDateTime.now();
        this.number = nextNumber();
    }

    public Basket getBasket() {
        return basket;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getOrderTime() {
        return orderTime;
    }

    public Integer getNumber() {
        return number;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void showOrder() {
        System.out.println("Номер заказа: " + number);
        basket.showBasket();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Время заказа: " + orderTime.format(formatter));
        System.out.println("Статус заказа: " + status);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return "Заказ " + number + "   " + orderTime.format(formatter) + "   " + status;
    }

    protected static Integer i = 0;

    protected Integer nextNumber() {
        return i++;
    }
}
