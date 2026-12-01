import java.util.Locale;

/** Console presentation of fines. The only class in this kata that writes output. */
public class FinePrinter {
    public void print(FineReceipt receipt) {
        System.out.printf(Locale.ROOT, "Fine for %s: EUR %.2f%n",
            receipt.title(), receipt.amount());
    }

    public void printTotal(double total) {
        System.out.printf(Locale.ROOT, "Total outstanding: EUR %.2f%n", total);
    }
}
