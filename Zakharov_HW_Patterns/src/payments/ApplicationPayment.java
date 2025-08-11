package payments;

public class ApplicationPayment implements Payment {
    @Override
    public void pay(Order order) {
        order.setStatus("Оплачен");
        System.out.println("Заказ номер " + order.number + " успешно оплачен через банковское приложение");
    }
}
