import payments.*;
import products.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в магазинчик сладостей \"Сладкий пёс\"!");
        System.out.println();

        ProductsSource productsSource = OrdinaryProductsSource.getInstance();
        Basket basket = new Basket();
        List<Order> orderList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        Menu mainMenu = new Menu("Главное меню.",
                "Выберите номер опции:",
                List.of("1) Показать все товары",
                        "2) Фильтр товаров",
                        "3) Добавить товар в корзину по артикулу",
                        "4) Перейти в корзину",
                        "5) Перейти в заказы",
                        "6) Выйти"));

        int choice = 0;
        while (choice != 6) {
            mainMenu.showMenu();

            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    productsSource.showAllProducts();
                    System.out.println();
                    break;
                case 2:
                    Menu filterMenu = new Menu("Фильтр товаров.",
                            "Выберите способ фильртации:",
                            List.of("1) По категории",
                                    "2) По цене",
                                    "3) По производителю"));
                    filterMenu.showMenu();
                    System.out.println();

                    Filter filter = new Filter(productsSource);
                    choice = scanner.nextInt();
                    switch (choice) {
                        case 1:
                            System.out.println("Выберите номер категории:");
                            for (int i = 0; i < productsSource.getCategories().size(); i++) {
                                System.out.println(i + 1 + ") " + productsSource.getCategories().get(i));
                            }
                            System.out.println();
                            choice = scanner.nextInt();
                            filter.showFilterCategory(productsSource.getCategories().get(choice - 1));
                            break;
                        case 2:
                            System.out.print("Введите минимальную цену, р: ");
                            int minPrice = scanner.nextInt();
                            System.out.print("Введите максимальную цену, р: ");
                            int maxPrice = scanner.nextInt();
                            System.out.println();
                            filter.showFilterPrice(minPrice, maxPrice);
                            break;
                        case 3:
                            System.out.println("Выберите номер производителя:");
                            for (int i = 0; i < productsSource.getProducers().size(); i++) {
                                System.out.println(i + 1 + ") " + productsSource.getProducers().get(i));
                            }
                            System.out.println();
                            choice = scanner.nextInt();
                            filter.showFilterProducer(productsSource.getProducers().get(choice - 1));
                            break;
                        default:
                            System.out.println("Введено неверное число");
                            System.out.println();
                    }
                    break;
                case 3:
                    System.out.print("Введите артикул товара: ");
                    int item = scanner.nextInt();
                    try {
                        basket.addProduct(productsSource.getProductByItem(item));
                        System.out.println("Товар " + productsSource.getProductByItem(item) + " добавлен в корзину");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    System.out.println();
                    break;
                case 4:
                    System.out.println("Ваша корзина:");
                    basket.showBasket();
                    System.out.println();
                    Menu basketMenu = new Menu("Меню корзины.",
                            "Выберите опцию:",
                            List.of("1) Оформить заказ",
                                    "2) Удалить товар из корзины",
                                    "3) Очистить корзину",
                                    "4) Вернуться в главное меню"));
                    basketMenu.showMenu();
                    System.out.println();
                    choice = scanner.nextInt();
                    switch (choice) {
                        case 1:
                            Order order = new Order(basket.clone());
                            orderList.add(order);
                            basket.clearBasket();
                            System.out.println("Заказ оформлен");
                            System.out.println();
                            break;
                        case 2:
                            System.out.println("Введите артикул товара для удаления из корзины: ");
                            int item1 = scanner.nextInt();
                            try {
                                basket.removeProduct(productsSource.getProductByItem(item1));
                                System.out.println("Товар " + productsSource.getProductByItem(item1) + " удален из корзины");
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                            System.out.println();
                            break;
                        case 3:
                            basket.clearBasket();
                            System.out.println("Корзина очищена");
                            System.out.println();
                            break;
                        case 4:
                            break;
                        default:
                            System.out.println("Введено неверное число");
                            System.out.println();
                    }
                    break;
                case 5:
                    System.out.println("Ваши заказы: ");
                    for (Order order : orderList) {
                        System.out.println(order);
                    }
                    System.out.println();
                    Menu orderMenu = new Menu("Меню заказов.",
                            "Выберите опцию:",
                            List.of("1) Посмотреть детали заказа",
                                    "2) Оплатить заказ",
                                    "3) Отменить заказ",
                                    "4) Вернуться в главное меню"));
                    orderMenu.showMenu();
                    System.out.println();
                    choice = scanner.nextInt();
                    switch (choice) {
                        case 1:
                            System.out.print("Введите номер просматриваемого заказа: ");
                            int number0 = scanner.nextInt();
                            for (Order order : orderList) {
                                if (order.getNumber() == number0) {
                                    order.showOrder();
                                    break;
                                }
                            }
                            System.out.println();
                            break;
                        case 2:
                            System.out.print("Введите номер оплачиваемого заказа: ");
                            int number1 = scanner.nextInt();
                            System.out.print("Введите 1 для оплаты картой напрямую и 2 для оплаты через приложение банка: ");
                            choice = scanner.nextInt();
                            for (Order order : orderList) {
                                if (order.getNumber() == number1) {
                                    if (order.getStatus().equals("Создан")) {
                                        if (choice == 1) {
                                            Payment payment = new CreditCardPayment();
                                            payment.pay(order);
                                        } else if (choice == 2) {
                                            Payment payment = new ApplicationPayment();
                                            payment.pay(order);
                                        } else System.out.println("Тип оплаты не определен");
                                    } else System.out.println("Неверный статус заказа, оплата невозможна");
                                    break;
                                }
                            }
                            System.out.println();
                            break;
                        case 3:
                            System.out.print("Введите номер отменяемого заказа: ");
                            int number2 = scanner.nextInt();
                            for (Order order : orderList) {
                                if (order.getNumber() == number2) {
                                    order.setStatus("Отменен");
                                    System.out.println("Заказ номер " + number2 + " отменен");
                                    System.out.println();
                                    break;
                                }
                            }
                            System.out.println();
                            break;
                        case 4:
                            break;
                        default:
                            System.out.println("Введено неверное число");
                            System.out.println();
                    }
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Введено неверное число");
                    System.out.println();
            }
        }
        System.out.println("До новых встреч в \"Сладком пёсе\"!");
    }
}