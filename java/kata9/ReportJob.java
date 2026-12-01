import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * A report ready to be exported. It is built complete (no prepare-then-run
 * ordering to remember), delegates formatting to the injected writers and
 * performs no I/O.
 */
public class ReportJob {
    private final String title;
    private final List<SaleRow> rows;
    private final Map<String, ReportWriter> writersByFormat = new HashMap<>();

    public ReportJob(String title, List<Sale> sales, Collection<ReportWriter> writers) {
        this.title = Objects.requireNonNull(title, "title");
        this.rows = sales.stream().map(SaleRow::from).toList();
        for (ReportWriter writer : writers) {
            if (writersByFormat.put(writer.format(), writer) != null) {
                throw new IllegalArgumentException("Duplicate format: " + writer.format());
            }
        }
    }

    public String title() {
        return title;
    }

    public String run(String format) {
        ReportWriter writer = writersByFormat.get(format);
        if (writer == null) {
            throw new IllegalArgumentException("Unknown format: " + format);
        }
        return writer.write(rows);
    }
}
