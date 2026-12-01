import java.util.Scanner;

public class NilaiMhs07 {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    public static double inputNilai(Scanner sc, String label) {
        System.out.print("Nilai " + label + ": ");
        double nilai = sc.nextDouble();
        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, ulangi!");
            System.out.print("Nilai " + label + ": ");
            nilai = sc.nextDouble();
        }
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String lagi;

        do {
            System.out.println("\n--- Mahasiswa ke-" + (jumlahMhs + 1) + " ---");
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Kuis");
            double uts = inputNilai(sc, "UTS");
            double uas = inputNilai(sc, "UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilai(sc, "Tugas " + i);
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("Nama        : " + nama);
            System.out.println("Nilai Akhir : " + na);
            System.out.println("Status      : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
            sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP KELAS ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMhs);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}