/**
 * Rule that decides how much a loan costs the borrower.
 * New policies are added by implementing this interface, not by editing callers.
 */
public interface FinePolicy {
    double fineFor(Loan loan);
}
