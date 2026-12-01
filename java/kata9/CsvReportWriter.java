import java.util.List;
import java.util.Locale;

public class CsvReportWriter implements ReportWriter {
    private static final String HEADER = "product,units,revenue\n";

    @Override
    public String format() {
        return "csv";
    }

    @Override
    public String write(List<SaleRow> rows) {
        StringBuilder result = new StringBuilder(HEADER);
        for (SaleRow row : rows) {
            result.append(row.product()).append(',')
                .append(row.units()).append(',')
                .append(String.format(Locale.ROOT, "%.2f", row.revenue())).append('\n');
        }
        return result.toString();
    }
}
