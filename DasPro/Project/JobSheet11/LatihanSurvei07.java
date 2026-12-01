package JobSheet11;

import java.util.Scanner;

public class LatihanSurvei07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;
        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        // 1. Menyimpan hasil survei dari user
        System.out.println("=== SILAKAN ISI DATA SURVEI (Nilai 1 - 5) ===");
        for (int i = 0; i < survei.length; i++) {
            System.out.println("\nResponden ke-" + (i + 1) + ":");
            for (int j = 0; j < survei[i].length; j++) {
                System.out.print("  Pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = sc.nextInt();
            }
        }

        // 2. Menampilkan nilai rata-rata untuk setiap responden
        System.out.println("\n--- RATA-RATA TIAP RESPONDEN ---");
        double totalSemuaData = 0;
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
                totalSemuaData += survei[i][j];
            }
            double rataResponden = totalResponden / survei[i].length;
            System.out.println("Responden ke-" + (i + 1) + " = " + rataResponden);
        }

        // 3. Menampilkan nilai rata-rata untuk setiap pertanyaan
        System.out.println("\n--- RATA-RATA TIAP PERTANYAAN ---");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                totalPertanyaan += survei[i][j];
            }
            double rataPertanyaan = totalPertanyaan / JUMLAH_RESPONDEN;
            System.out.println("Pertanyaan ke-" + (j + 1) + " = " + rataPertanyaan);
        }

        // 4. Menampilkan nilai rata-rata secara keseluruhan
        double rataKeseluruhan = totalSemuaData / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN);
        System.out.println("\n=================================");
        System.out.println("Rata-rata Keseluruhan Survei = " + rataKeseluruhan);
        System.out.println("=================================");

        sc.close();
    }
}