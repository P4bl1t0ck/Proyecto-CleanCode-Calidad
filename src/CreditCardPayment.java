public class CreditCardPayment extends Payment {
    // Immediate payment: the full amount is collected now.
    protected long collectNow(long amountCents) { return amountCents; }
}
