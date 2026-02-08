public interface IPayment {
    void processPayment(double amount);
}
public class CreditCardPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата картой: " + amount + " тг");
    }
}
public class PayPalPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата через PayPal: " + amount + " тг");
    }
}
public class BankTransferPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Банковский перевод: " + amount + " тг");
    }
}
