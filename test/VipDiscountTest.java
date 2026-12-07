// Additional OCP scenario: the VIP policy (20 %) was added as a new DiscountRule
// without modifying DiscountCalculator.
public class VipDiscountTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }
    public static void main(String[] args) {
        DiscountCalculator calculator =
                new DiscountCalculator(new RegularDiscount(), new PremiumDiscount(), new VipDiscount());
        Order vip = new Order("V1", 10000, "VIP");
        check("VIP discount", calculator.finalAmount(vip) == 8000);
        OrderService service = new OrderService();
        check("VIP order processed", service.processOrder(vip, new CreditCardPayment()) == 8000);
        System.out.println("Passed: " + passed);
    }
}
