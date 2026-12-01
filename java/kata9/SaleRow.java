public record SaleRow(String product, int units, double revenue) {
    public static SaleRow from(Sale sale) {
        return new SaleRow(sale.product(), sale.units(), sale.units() * sale.unitPrice());
    }
}
