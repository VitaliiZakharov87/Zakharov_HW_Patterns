package payments;

public class CreditCardPayment implements Payment {
    @Override
    public void pay(Order order) {
        order.setStatus("Оплачен");
        System.out.println("Заказ номер " + order.number + " успешно оплачен напрямую кредитной картой");
    }
}
