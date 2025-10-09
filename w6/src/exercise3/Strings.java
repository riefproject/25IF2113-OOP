package exercise3;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        String[] stringList;
        int size;

        Scanner scan = new Scanner(System.in);

        System.out.print("\nHow many strings do you want to sort? ");
        size = scan.nextInt();

        // untuk "membersihkan" sisa enter dari scan.nextInt() di atas, sebelum kita pakai scan.nextLine().
        scan.nextLine();

        stringList = new String[size];

        System.out.println("\nEnter the strings...");
        for (int i = 0; i < size; i++) {
            stringList[i] = scan.nextLine();
        }

        // Karena String juga implementasi Comparable, kita bisa langsung pakai
        // metode sorting yang sama.
        Sorting.insertionSort(stringList);

        System.out.println("\nYour strings in sorted order...");
        for (String str : stringList) {
            System.out.println(str);
        }
        System.out.println();
    }
}