import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Orchestrates the dispatch workflow. Every step is delegated to an injected
 * collaborator, so this class owns the order of the steps and nothing else.
 * It holds no "current parcel": each call receives the parcel it works on.
 */
public class DispatchService {
    private final RateCalculator rates;
    private final LabelFormatter labels;
    private final DispatchStore store;
    private final LabelPrinter labelPrinter;
    private final Notifier notifier;
    private final AuditLog audit;
    private final List<DispatchRecord> dispatched = new ArrayList<>();

    public DispatchService(
        RateCalculator rates,
        LabelFormatter labels,
        DispatchStore store,
        LabelPrinter labelPrinter,
        Notifier notifier,
        AuditLog audit
    ) {
        this.rates = Objects.requireNonNull(rates, "rates");
        this.labels = Objects.requireNonNull(labels, "labels");
        this.store = Objects.requireNonNull(store, "store");
        this.labelPrinter = Objects.requireNonNull(labelPrinter, "labelPrinter");
        this.notifier = Objects.requireNonNull(notifier, "notifier");
        this.audit = Objects.requireNonNull(audit, "audit");
    }

    public double quote(Parcel parcel) {
        double total = rates.quote(parcel);
        audit.add("QUOTED " + parcel.reference() + " EUR " + total);
        return total;
    }

    /**
     * Dispatching re-quotes on purpose: the audit trail then records the price
     * that was actually charged, in addition to any earlier informational quote.
     */
    public double dispatch(Parcel parcel) throws IOException {
        double amount = quote(parcel);
        store.save(parcel, amount);
        labelPrinter.print(labels.format(parcel));
        notifier.send(parcel);
        dispatched.add(new DispatchRecord(parcel, amount));
        return amount;
    }

    public DispatchSummary summary() {
        return DispatchSummary.of(dispatched, audit.entries().size());
    }
}
