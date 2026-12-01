package JobSheet12;

public class PengunjungCafe07 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);

            // No. 2
            // System.out.println("Daftar Nama Pengunjung:");
            // for (String nama : namaPengunjung) {
            // System.out.println("- " + nama);

            // No. 3
            // static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {

            // // No. 3 (a)
            // // static void daftarPengunjung(String... namaPengunjung, int nomorMeja) {

            // // No. 3 (b)
            // // static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) {

            // System.out.println("Nomor Meja: " + nomorMeja);
            // System.out.println("Daftar Nama Pengunjung:");
            // for (String nama : namaPengunjung) {
            // System.out.println("- " + nama);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        // // No. 1
        // // daftarPengunjung();

        // // No. 2
        // // String[] tamu = { "Ali", "Budi", "Citra" };
        // // daftarPengunjung(tamu);

        // // No. 3
        // daftarPengunjung(1, "Ali", "Budi", "Citra");
        // daftarPengunjung(2, "Andi");
        // daftarPengunjung(3); // Tanpa nama pengunjung tetap valid
        // }

        // No. 4
        // static int hitungTotalBelanja(int... harga) {
        // int total = 0;
        // for (int h : harga) {
        // total += h;
        // }
        // return total;
        // }

        // public static void main(String[] args) {
        // int total1 = hitungTotalBelanja(15000); // 1 argumen
        // int total3 = hitungTotalBelanja(15000, 20000, 10000); // 3 argumen
        // int total5 = hitungTotalBelanja(15000, 20000, 22000, 12000, 18000); // 5
        // argumen

        // System.out.println("Total belanja (1 item) : Rp" + total1);
        // System.out.println("Total belanja (3 item) : Rp" + total3);
        // System.out.println("Total belanja (5 item) : Rp" + total5);
        // }
    }
}