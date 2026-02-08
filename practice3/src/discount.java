public interface DiscountRule {
    double apply(double amount);
}
public class PercentageDiscountRule implements DiscountRule {

    private double percent;

    public PercentageDiscountRule(double percent) {
        this.percent = percent;
    }

    @Override
    public double apply(double amount) {
        return amount - (amount * percent / 100);
    }
}
