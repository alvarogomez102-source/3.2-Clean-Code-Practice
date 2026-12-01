import java.io.IOException;

/** Persistence of a dispatched parcel and its charged amount. */
public interface DispatchStore {
    void save(Parcel parcel, double amount) throws IOException;
}
