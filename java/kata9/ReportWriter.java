import java.util.List;

/**
 * Produces one report format. Each implementation supports exactly one format,
 * so none of them has to promise (or reject) operations it does not offer.
 * A new format is a new implementation; existing ones stay untouched.
 */
public interface ReportWriter {
    /** Format name used to select this writer, e.g. "csv". */
    String format();

    String write(List<SaleRow> rows);
}
