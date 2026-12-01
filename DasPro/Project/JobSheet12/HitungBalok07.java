package JobSheet12;

import java.util.Scanner;

public class HitungBalok07 {
    // Tanpa fungsi
    // public static void main(String[] args) {
    // Scanner input = new Scanner(System.in);
    // int p, l, t, L, vol;

    // System.out.println("Masukkan panjang");
    // p = input.nextInt();
    // System.out.println("Masukkan lebar");
    // l = input.nextInt();
    // System.out.println("Masukkan tinggi");
    // t = input.nextInt();

    // L = p * l;
    // System.out.println("Luas persegi panjang adalah " + L);
    // vol = p * l * t;
    // System.out.println("Volume balok adalah " + vol);

    // input.close();
    // }

    // Dengan fungsi
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        // No. 5
        // for (int i = 1; i <= 3; i++) {
        // System.out.println("\n=== Balok ke-" + i + " ===");

        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        // L = hitungLuas(p, l);
        // System.out.println("Luas Persegi Panjang adalah " + L);

        // int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
        // System.out.println("Luas Permukaan Balok ke-" + i + " adalah " +
        // luasPermukaan);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);
        // System.out.println("Volume Balok ke- " + i + "adalah " + vol);
        // }

        // No. 3
        // vol = hitungVolume(p, l, t);
        // System.out.println("Volume Balok adalah " + vol);

        input.close();
    }
}