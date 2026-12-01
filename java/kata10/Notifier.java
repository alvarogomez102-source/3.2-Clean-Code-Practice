/** Tells the customer their parcel has gone. Other channels implement this too. */
public interface Notifier {
    void send(Parcel parcel);
}
