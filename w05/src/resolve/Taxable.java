package resolve;

public interface Taxable {
    public static final double taxRate = 0.06;
    double calculateTax();

    default double calculateTotalPrice(double price) {
        return price + calculateTax();
    }
}
