import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;

public class CsvDispatchStore implements DispatchStore {
    private static final String HEADER = "reference,country,weight,express,insured,total\n";

    private final Path path;

    public CsvDispatchStore(Path path) {
        this.path = Objects.requireNonNull(path, "path");
    }

    @Override
    public void save(Parcel parcel, double amount) throws IOException {
        if (!Files.exists(path)) {
            Files.writeString(path, HEADER, StandardCharsets.UTF_8, StandardOpenOption.CREATE);
        }
        String line = parcel.reference() + "," + parcel.destinationCountry() + ","
            + parcel.weightKg() + "," + parcel.express() + ","
            + parcel.insured() + "," + amount + "\n";
        Files.writeString(path, line, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
    }
}
