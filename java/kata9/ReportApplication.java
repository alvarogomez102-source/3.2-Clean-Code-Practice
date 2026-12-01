import java.util.List;
import java.util.Locale;

/** Composition root: chooses the available formats, runs the exports and shows the results. */
public class ReportApplication {
    public void run() {
        ReportJob job = new ReportJob(
            "Monthly sales",
            List.of(
                new Sale("Keyboard", 3, 45.0),
                new Sale("Mouse", 5, 18.0)
            ),
            List.of(new CsvReportWriter(), new JsonReportWriter())
        );
        export(job, "csv");
        export(job, "json");
    }

    private void export(ReportJob job, String format) {
        String content = job.run(format);
        System.out.println("Exported " + job.title() + " as " + format.toUpperCase(Locale.ROOT));
        System.out.println(content);
    }
}
