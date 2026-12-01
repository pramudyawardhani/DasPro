package JobSheet11;

// Langkah 1: Kerangka BioskopWithScanner.java 
import java.util.Scanner;

public class BioskopWithScanner07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris, kolom, menu;
        boolean jalan = true;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        // Langkah 2: Input penonton dengan Scanner
        while (jalan) {

            // No 2: Menambahkan kode
            // TAMBAHAN No.2: tampilan menu
            System.out.println("\n===== MENU =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                do {
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    System.out.print("Masukkan baris: ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = sc.nextInt();
                    sc.nextLine();

                    // No. 3: Menangani baris tidak tersedia
                    if (baris < 1 || baris > penonton.length) {
                        System.out.println("Baris tidak tersedia! Pilih 1 - " + penonton.length);
                    } else if (kolom < 1 || kolom > penonton[baris - 1].length) {
                        System.out.println("Kolom tidak tersedia! Pilih 1 - " + penonton[baris - 1].length);
                        // No. 4: Peringatan kursi tidak tersedia
                    } else if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("Kursi sudah terisi oleh " + penonton[baris - 1][kolom - 1]
                                + ". Pilih kursi lain!");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                    }

                    System.out.print("Input penonton lainnya? (y/n): ");
                    pilihan = sc.nextLine();
                } while (pilihan.equalsIgnoreCase("y"));

            } else if (menu == 2) {
                // No.5: null diganti ***
                System.out.println("\n--- Daftar Penonton ---");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        String isi = (penonton[i][j] == null) ? "***" : penonton[i][j]; // No.5
                        System.out.print(isi + "\t");
                    }
                    System.out.println();
                }

            } else if (menu == 3) {
                System.out.println("Terima kasih!");
                jalan = false;
            } else {
                System.out.println("Menu tidak valid!");
            }
        }
        sc.close();
    }
}