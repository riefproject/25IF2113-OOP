package resolve;

import java.time.LocalDate;

public class Food extends Goods {
    private int calories;
    private LocalDate expiryDate;

    public Food(String productID, String name, double price, int calories, LocalDate expiryDate) {
        super(productID, name, price);
        this.calories = calories;
        this.expiryDate = expiryDate;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public void display() {
        super.display(); // Panggil display dari parent dulu
        System.out.printf("%-15s: %d kcal%n", "Calories", calories);
        System.out.printf("%-15s: %s%n", "Expires on", expiryDate);
    }
}