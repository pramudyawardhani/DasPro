import java.util.Scanner;

public class Pegawai_07 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int max = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > max) {
                max = jamKerja[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[n];
        int[][] jam = new int[n][5]; // baris = pegawai, kolom = hari
        int[] totalPerHari = new int[5];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Pegawai ke-" + (i + 1) + " ---");
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();

                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = sc.nextInt();
                }
                totalPerHari[j] += jam[i][j];
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP PER PEGAWAI ===");
        for (int i = 0; i < n; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jam[i][j];
            }
            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("Nama                  : " + nama[i]);
            System.out.println("Total jam kerja       : " + totalJam);
            System.out.println("Jam terbanyak sehari  : " + terbanyak);
            System.out.println("Status                : " + status);
            System.out.println();
        }

        System.out.println("=== TOTAL JAM KERJA PER HARI ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari[j] + " jam");
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari "
                + (hariTertinggi + 1) + " (" + totalPerHari[hariTertinggi] + " jam)");

        sc.close();
    }
}