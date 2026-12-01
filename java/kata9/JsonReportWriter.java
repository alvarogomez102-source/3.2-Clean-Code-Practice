import java.util.List;
import java.util.Locale;

public class JsonReportWriter implements ReportWriter {
    @Override
    public String format() {
        return "json";
    }

    @Override
    public String write(List<SaleRow> rows) {
        StringBuilder result = new StringBuilder("[\n");
        for (int i = 0; i < rows.size(); i++) {
            SaleRow row = rows.get(i);
            result.append(String.format(Locale.ROOT,
                "  {\"product\":\"%s\",\"units\":%d,\"revenue\":%.2f}",
                row.product(), row.units(), row.revenue()
            ));
            if (i < rows.size() - 1) result.append(',');
            result.append('\n');
        }
        return result.append(']').toString();
    }
}
