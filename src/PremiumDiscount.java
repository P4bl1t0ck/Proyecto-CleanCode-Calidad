public class PremiumDiscount implements DiscountRule {
    public boolean appliesTo(Order order) { return "PREMIUM".equals(order.getCustomerType()); }
    public int percentage() { return 10; }
}
