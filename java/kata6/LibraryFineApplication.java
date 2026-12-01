import java.util.List;

/** Composition root: wires the policy, the calculator and the printer together. */
public class LibraryFineApplication {
    public void run() {
        LoanLedger ledger = new LoanLedger(List.of(
            new Loan("Clean Code", 3, false),
            new Loan("Tidy First?", 12, true),
            new Loan("Code That Fits in Your Head", 30, false)
        ));
        FineCalculator calculator = new FineCalculator(new StandardFinePolicy());
        FinePrinter printer = new FinePrinter();

        for (FineReceipt receipt : ledger.receipts(calculator)) {
            printer.print(receipt);
        }
        printer.printTotal(ledger.totalOutstanding(calculator));
    }
}
