public class ContohEksepsi3 {
    public static void main(String[] args) {
        int pembilang = 5;
        int penyebut = 0;
        try {
            int hasil = pembilang / penyebut;
            System.out.println("Hasil = " + hasil);

        } catch (Exception x){
            System.out.println("error: terdapat error pembagian nol");
        }
    }
}
