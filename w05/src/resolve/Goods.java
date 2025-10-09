package resolve;

public abstract class Goods {
    private String productID;
    private String name;
    private double price;

    public Goods(String productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    public String getProductID() {
        return productID;
    }
    public void setProductID(String productID) {
        this.productID = productID;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void display() {
        System.out.printf("%-15s: %s%n", "ID", productID);
        System.out.printf("%-15s: %s%n", "Name", name);
        System.out.printf("%-15s: $%.2f%n", "Price", price);
    }
}
