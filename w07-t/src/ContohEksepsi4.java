public class ContohEksepsi4 {
    public static void main(String[] args) {
        int pembilang = 5;
        int penyebut = 0;
        try {
            int hasil = pembilang / penyebut;
            System.out.println("hasil = " + hasil);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        System.out.println("Statement setelah blok try catch");
    }
}
