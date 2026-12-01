package JobSheet09;
import java.util.Scanner;

public class ArrayNilai07 {
    public static void main(String[] args) {
        int[] nilaiAkhir = new int[10];
        Scanner input = new Scanner(System.in);
        int jumlahLulus = 0, jumlahTidakLulus = 0;

        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiAkhir[i] = input.nextInt();
        }

        // for (int i = 0; i < nilaiAkhir.length; i++) {
        //     String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
        //     System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
        // }

        // Menghitung jumlah mahasiswa lulus & tidak lulus
        for (int i = 0; i < nilaiAkhir.length; i++) {
        String status;
            if (nilaiAkhir[i] > 70) {
                status = "LULUS";
                jumlahLulus++;
            } else {
                status = "TIDAK LULUS";
                jumlahTidakLulus++;
            }
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
        }

        System.out.println("Jumlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + jumlahTidakLulus);
        
        // foreach langkah 5
        // int no = 1;
        // for (int nilai : nilaiAkhir) {
        //     String status = (nilai > 70) ? "LULUS" : "TIDAK LULUS";
        //     System.out.println("Mahasiswa ke-" + no + ": " + nilai + " (" + status + ")");
        //     no++;
        // }

        // Menampilkan mahasiswa yang lulus SAJA 
        // for (int i = 0; i < nilaiAkhir.length; i++) {
        // if (nilaiAkhir[i] > 70) {
        // System.out.println("Mahasiswa ke-" + (i + 1) + " : " + nilaiAkhir[i] + " (LULUS)");
        //     }
        // }
        input.close();
    }
}