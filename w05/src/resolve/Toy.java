package resolve;

public class Toy extends Goods implements Taxable {
    private int minimumAge;

    public Toy(String productID, String name, double price, int minimumAge) {
        super(productID, name, price); // panggil constructor parent yang udah diupdate
        this.minimumAge = minimumAge;
    }

    public int getMinimumAge() {
        return minimumAge;
    }

    public void setMinimumAge(int minimumAge) {
        this.minimumAge = minimumAge;
    }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    public double calculateTotalPrice() {
        return calculateTotalPrice(getPrice());
    }
}
