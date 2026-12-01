import java.util.List;

/** Totals over a set of dispatches. Pure data: how it is shown is the caller's concern. */
public record DispatchSummary(
    int dispatches,
    int express,
    int international,
    double revenue,
    int auditEntries
) {
    public static DispatchSummary of(List<DispatchRecord> records, int auditEntries) {
        double revenue = 0;
        int express = 0;
        int international = 0;
        for (DispatchRecord record : records) {
            revenue += record.amount();
            if (record.parcel().express()) {
                express++;
            }
            if (record.parcel().region() == Region.INTERNATIONAL) {
                international++;
            }
        }
        return new DispatchSummary(records.size(), express, international, revenue, auditEntries);
    }
}
