public class DeferredPayment extends Payment {
    // Deferred payment: nothing is collected now; the full amount stays pending.
    protected long collectNow(long amountCents) { return 0; }
}
