import java.util.List;

/** Holds the loans of a borrower and aggregates what is owed. Has no I/O. */
public class LoanLedger {
    private final List<Loan> loans;

    public LoanLedger(List<Loan> loans) {
        this.loans = List.copyOf(loans);
    }

    public List<FineReceipt> receipts(FineCalculator calculator) {
        return loans.stream().map(calculator::receiptFor).toList();
    }

    public double totalOutstanding(FineCalculator calculator) {
        double total = 0;
        for (Loan loan : loans) {
            total += calculator.amountFor(loan);
        }
        return total;
    }
}
