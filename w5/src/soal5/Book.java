package soal5;

public class Book extends Goods implements Taxable{
    private String author;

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
}
