/**
 * Common contract for every payment modality.
 *
 * pay(amountCents):
 *  - Precondition: amountCents is the final order amount, greater than 0.
 *  - Postcondition: returns the cents collected NOW, between 0 and amountCents (inclusive).
 *    The rest (amountCents - returned value) stays pending under the modality's own terms.
 *  - Every modality accepts the order: a valid amount never makes it fail.
 *
 * pay() is final and checks the contract, so consumers such as OrderService can rely on it
 * for any subtype. Subtypes only decide how much is collected now, in collectNow().
 */
public abstract class Payment {
    public final long pay(long amountCents) {
        if (amountCents <= 0)
            throw new IllegalArgumentException("Amount must be positive");
        long collected = collectNow(amountCents);
        if (collected < 0 || collected > amountCents)
            throw new IllegalStateException("Collected amount out of range: " + collected);
        return collected;
    }

    // Cents collected now for a positive amount; must be between 0 and amountCents.
    protected abstract long collectNow(long amountCents);
}
