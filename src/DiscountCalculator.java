import java.util.Arrays;
import java.util.List;

public class DiscountCalculator {
    private final List<DiscountRule> rules;

    public DiscountCalculator(DiscountRule... rules) {
        this.rules = Arrays.asList(rules.clone());
    }

    // The first rule that applies sets the percentage; with no matching rule there is no discount.
    public long finalAmount(Order order) {
        int percentage = 0;
        for (DiscountRule rule : rules) {
            if (rule.appliesTo(order)) {
                percentage = rule.percentage();
                break;
            }
        }
        return order.getTotalCents() - order.getTotalCents() * percentage / 100;
    }
}
