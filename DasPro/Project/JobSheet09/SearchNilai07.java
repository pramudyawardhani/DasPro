package JobSheet09;

public class SearchNilai07 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        int key = 100;
        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }

        // Modifikasi input pengguna & pesan tidak ditemukan
        // Scanner input = new Scanner(System.in);
        // System.out.print("Masukkan banyaknya elemen array: ");
        // int n = input.nextInt();
        // int[] nilai = new int[n];

        // for (int i = 0; i < nilai.length; i++) {
        //     System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
        //     nilai[i] = input.nextInt();
        // }

        // System.out.print("Masukkan nilai yang dicari (key): ");
        // int key = input.nextInt();
        // boolean ditemukan = false;

        // for (int i = 0; i < nilai.length; i++) {
        //     if (nilai[i] == key) {
        //         System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
        //         ditemukan = true;
        //         break;
        //     }
        // }
        // if (!ditemukan) {
        //     System.out.println("Nilai yang dicari tidak ditemukan: " + key
        //             + " tidak ada di dalam array yang berisi " + nilai.length + " data.");
        // }
        // input.close();
    }
}