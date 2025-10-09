package soal5;

public class Toy extends Goods implements Taxable{
    private int minimumAge;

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
}
