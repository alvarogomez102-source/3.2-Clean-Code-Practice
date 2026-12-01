import java.util.Objects;

/**
 * Computes fines. It never prints, so any screen can ask for an amount
 * (or a receipt) and decide for itself how to present it.
 */
public class FineCalculator {
    private final FinePolicy policy;

    public FineCalculator(FinePolicy policy) {
        this.policy = Objects.requireNonNull(policy, "policy");
    }

    public double amountFor(Loan loan) {
        return policy.fineFor(loan);
    }

    public FineReceipt receiptFor(Loan loan) {
        return new FineReceipt(loan.title(), amountFor(loan));
    }
}
