public class LabelFormatter {
    public String format(Parcel parcel) {
        return parcel.reference() + " | " + parcel.region().name() + " | "
            + (parcel.express() ? "EXPRESS" : "STANDARD");
    }
}
