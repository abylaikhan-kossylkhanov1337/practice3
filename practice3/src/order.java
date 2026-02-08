import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<OrderItem> items = new ArrayList<>();
    private IPayment payment;
    private IDelivery delivery;
    private DiscountCalculator discountCalculator;

    public Order(IPayment payment, IDelivery delivery, DiscountCalculator discountCalculator) {
        this.payment = payment;
        this.delivery = delivery;
        this.discountCalculator = discountCalculator;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double calculateTotalPrice() {
        double sum = items.stream()
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();

        return discountCalculator.applyDiscounts(sum);
    }

    public void pay() {
        payment.processPayment(calculateTotalPrice());
    }

    public void deliver() {
        delivery.deliverOrder(this);
    }
}
