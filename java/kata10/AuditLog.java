import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AuditLog {
    private final List<String> entries = new ArrayList<>();

    public void add(String entry) {
        entries.add(entry);
    }

    public List<String> entries() {
        return Collections.unmodifiableList(entries);
    }
}
