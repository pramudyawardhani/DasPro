package JobSheet14;

import java.util.Locale;
import java.util.Scanner;

public class Tugas2 {
    static double hitungHargaAkhir(double harga, int tahap) {
        if (tahap == 0) { // Base case
            return harga;
        } else { // Recursion call
            double hargaSebelum = hitungHargaAkhir(harga, tahap - 1);
            double hargaSesudah = hargaSebelum * 0.9; // diskon 10%
            System.out.println(String.format(Locale.forLanguageTag("id-ID"),
                    "Harga setelah diskon tahap %d: Rp%.2f", tahap, hargaSesudah));
            return hargaSesudah;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int tahap = sc.nextInt();

        System.out.println();
        double hargaAkhir = hitungHargaAkhir(hargaAwal, tahap);

        System.out.println();
        System.out.println(String.format(Locale.forLanguageTag("id-ID"),
                "Harga akhir: Rp%.2f", hargaAkhir));

        sc.close();
    }
}