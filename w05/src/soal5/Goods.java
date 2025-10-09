package soal5;

public class Goods {
    private String description;
    private int price;

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    public void display(){
        System.out.println("Description: " + description);
        System.out.println("Price: " + price);
    }
}
