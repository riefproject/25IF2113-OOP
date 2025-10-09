package resolve;

public class Book extends Goods implements Taxable {
    private String author;

    public Book(String productID, String name, double price, String author) {
        super(productID, name, price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public double calculateTax() {
        return getPrice() * taxRate;
    }

    public double calculateTotalPrice() {
        return calculateTotalPrice(getPrice());
    }
}
