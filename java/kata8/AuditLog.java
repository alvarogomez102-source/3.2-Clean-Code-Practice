import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Records what was sent. Storage only: how entries are displayed is up to the caller. */
public class AuditLog {
    private final List<String> entries = new ArrayList<>();

    public void add(String entry) {
        entries.add(entry);
    }

    public List<String> entries() {
        return Collections.unmodifiableList(entries);
    }
}
