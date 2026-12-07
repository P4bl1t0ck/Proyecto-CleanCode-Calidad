public class VipDiscount implements DiscountRule {
    public boolean appliesTo(Order order) { return "VIP".equals(order.getCustomerType()); }
    public int percentage() { return 20; }
}
