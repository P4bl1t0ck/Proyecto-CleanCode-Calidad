// A discount policy for one kind of customer.
// To support a new policy, create a new implementation; DiscountCalculator does not change.
public interface DiscountRule {
    boolean appliesTo(Order order);

    // Whole percentage (0-100) taken off the order total.
    int percentage();
}
