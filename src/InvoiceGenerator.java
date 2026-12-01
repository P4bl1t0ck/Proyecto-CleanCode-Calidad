public class InvoiceGenerator {
    //SRP Principle
    public String generateInvoice(
            Order order, long amount, long collected) {

        return "INVOICE " + order.getId()
            + " | total cents=" + amount
            + " | collected cents=" + collected;
    }
}
