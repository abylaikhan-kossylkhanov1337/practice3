public class Main {
    public static void main(String[] args) {

        // Способы оплаты, доставки и уведомлений — через интерфейсы (DIP)
        IPayment payment = new CreditCardPayment();
        IDelivery delivery = new CourierDelivery();
        INotification notification = new EmailNotification();

        // Калькулятор скидок
        DiscountCalculator discountCalculator = new DiscountCalculator();
        discountCalculator.addDiscountRule(new PercentageDiscountRule(10)); // 10% скидка

        // Заказ
        Order order = new Order(payment, delivery, discountCalculator);
        order.addItem(new OrderItem("Ноутбук", 1, 500_000));
        order.addItem(new OrderItem("Мышь", 2, 5_000));

        double totalPrice = order.calculateTotalPrice();
        order.pay();
        order.deliver();

        notification.sendNotification("Ваш заказ оформлен. Итоговая сумма: " + totalPrice + " тг");
    }
}
