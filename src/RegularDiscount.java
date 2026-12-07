public class RegularDiscount implements DiscountRule {
    public boolean appliesTo(Order order) { return "REGULAR".equals(order.getCustomerType()); }
    public int percentage() { return 5; }
}
