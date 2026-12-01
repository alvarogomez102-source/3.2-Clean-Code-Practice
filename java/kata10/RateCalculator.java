public class RateCalculator {
    private static final double INCLUDED_WEIGHT_KG = 2;
    private static final double PRICE_PER_EXTRA_KG = 3;
    private static final double EXPRESS_SURCHARGE = 12;
    private static final double INSURANCE_SURCHARGE = 6;
    private static final double TAX_MULTIPLIER = 1.07;

    public double quote(Parcel parcel) {
        double price = parcel.region().basePrice();
        if (parcel.weightKg() > INCLUDED_WEIGHT_KG) {
            price += (parcel.weightKg() - INCLUDED_WEIGHT_KG) * PRICE_PER_EXTRA_KG;
        }
        if (parcel.express()) {
            price += EXPRESS_SURCHARGE;
        }
        if (parcel.insured()) {
            price += INSURANCE_SURCHARGE;
        }
        return Math.round(price * TAX_MULTIPLIER * 100.0) / 100.0;
    }
}
