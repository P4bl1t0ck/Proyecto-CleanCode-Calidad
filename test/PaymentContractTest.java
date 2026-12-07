import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

// Additional LSP scenarios: both payment modalities honor the same Payment contract
// and OrderService treats them the same way (orders without discount, in cents).
public class PaymentContractTest {
    private static int passed;
    private static void check(String name, boolean condition) {
        if (!condition) throw new AssertionError(name);
        passed++;
        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();
        processes(service, new Order("L1", 10000, "OTHER"), new CreditCardPayment(), 10000, "Credit card");
        processes(service, new Order("L2", 10000, "OTHER"), new DeferredPayment(), 0, "Deferred");

        boolean rejected = false;
        try {
            new Payment() {
                protected long collectNow(long amountCents) { return amountCents + 1; }
            }.pay(10000);
        } catch (IllegalStateException e) {
            rejected = true;
        }
        check("Contract rejects collecting more than the amount", rejected);

        System.out.println("Passed: " + passed);
    }

    private static void processes(OrderService service, Order order, Payment payment,
                                  long expectedCollected, String name) {
        PrintStream console = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        long collected;
        System.setOut(new PrintStream(output, true));
        try {
            collected = service.processOrder(order, payment);
        } finally {
            System.setOut(console);
        }
        String printed = output.toString();
        System.out.print(printed);
        String id = order.getId();
        check(name + " collects " + expectedCollected + " now", collected == expectedCollected);
        check(name + " order stored", service.findOrder(id) == order);
        check(name + " invoice generated", printed.contains(
                "INVOICE " + id + " | total cents=10000 | collected cents=" + expectedCollected));
        check(name + " notification sent", printed.contains("EMAIL: Order confirmed: " + id));
    }
}
