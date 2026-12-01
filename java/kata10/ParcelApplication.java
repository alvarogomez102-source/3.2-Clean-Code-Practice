import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

/** Composition root: picks the concrete store, printer and notifier, and owns all console layout. */
public class ParcelApplication {
    private static final Path DISPATCH_FILE = Path.of("dispatches.csv");

    public void run() throws IOException {
        DispatchService service = new DispatchService(
            new RateCalculator(),
            new LabelFormatter(),
            new CsvDispatchStore(DISPATCH_FILE),
            new ConsoleLabelPrinter(),
            new ConsoleNotifier(),
            new AuditLog()
        );
        List<Parcel> parcels = List.of(
            new Parcel("PK-101", "ada@example.org", "ES", 1.5, false, false),
            new Parcel("PK-102", "grace@example.org", "FR", 3.0, true, true),
            new Parcel("PK-103", "margaret@example.org", "PT", 2.2, false, true)
        );
        for (Parcel parcel : parcels) {
            System.out.printf(Locale.ROOT, "Quote %s: EUR %.2f%n", parcel.reference(), service.quote(parcel));
            service.dispatch(parcel);
        }
        print(service.summary());
    }

    private void print(DispatchSummary summary) {
        System.out.printf(Locale.ROOT,
            "Dispatches: %d | Express: %d | International: %d | Revenue: EUR %.2f%n",
            summary.dispatches(), summary.express(), summary.international(), summary.revenue());
        System.out.println("Audit entries: " + summary.auditEntries());
    }
}
