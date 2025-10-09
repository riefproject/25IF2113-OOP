package resolve;

import java.time.LocalDate;
import java.time.Month;

public class MainTest {
    public static void main(String[] args) {
        Book book = new Book("BK-001", "The Lord of the Rings", 25.50, "J.R.R. Tolkien");
        Food food = new Food("FD-001", "Nasi Goreng", 2.50, 500, LocalDate.of(2025, Month.DECEMBER, 31));
        Toy toy = new Toy("TY-001", "LEGO Star Wars", 150.00, 8);

        System.out.println("--- Detail Inventaris Barang ---");
        System.out.println("\n--- Buku ---");
        book.display();
        System.out.printf("%-15s: %s%n", "Author", book.getAuthor());
        System.out.printf("%-15s: $%.2f%n", "Total Price", book.calculateTotalPrice());

        // Info makanan dengan tanggal kadaluwarsa
        System.out.println("\n--- Makanan ---");
        food.display();

        // Info mainan, juga dengan harga total
        System.out.println("\n--- Mainan ---");
        toy.display();
        System.out.printf("%-15s: %d tahun%n", "Usia Minimum", toy.getMinimumAge());
        System.out.printf("%-15s: $%.2f%n", "Total Price", toy.calculateTotalPrice());
    }
}