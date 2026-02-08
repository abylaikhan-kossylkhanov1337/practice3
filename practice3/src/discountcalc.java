import java.util.ArrayList;
import java.util.List;

public class DiscountCalculator {

    private List<DiscountRule> rules = new ArrayList<>();

    public void addDiscountRule(DiscountRule rule) {
        rules.add(rule);
    }

    public double applyDiscounts(double amount) {
        double result = amount;
        for (DiscountRule rule : rules) {
            result = rule.apply(result);
        }
        return result;
    }
}
