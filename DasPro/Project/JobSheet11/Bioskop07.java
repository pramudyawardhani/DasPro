package JobSheet11;

public class Bioskop07 {
    public static void main(String[] args) {

        // Langkah 2: Deklarasi dan instansiasi array 2 dimensi
        String[][] penonton = new String[4][2];

        // Langkah 3: Pengisian elemen penonton
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana";

        // Langkah 4: Menampilkan seluruh elemen
        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

        // No. 4: Menambahkan kode panjang array & panjang tiap baris
        // System.out.println(penonton.length);
        // System.out.println(penonton[0].length);
        // System.out.println(penonton[1].length);
        // System.out.println(penonton[2].length);
        // System.out.println(penonton[3].length);

        // No. 6: Modifikasi no. 4 & mencetak panjang tiap baris menggunakan for loop
        // System.out.println(penonton.length);
        // for (int i = 0; i < penonton.length; i++) {
        // System.out.println("Panjang baris ke-" + (i + 1) + ": " +
        // penonton[i].length);
        // }

        // No. 7: Modifikasi no. 5 untuk menampilkan panjang tiap baris menggunakan
        // foreach loop
        System.out.println(penonton.length);
        for (String[] barisPenonton : penonton) {
            System.out.println("Panjang baris: " + barisPenonton.length);
        }

        // No. 8: Menambahkan untuk menampilkan nama penonton pada baris ke-3
        // menggunakan for loop
        // System.out.println("Penonton pada baris ke-3: ");
        // for (int i = 0; i < penonton[2].length; i++) {
        // System.out.println(penonton[2][i]);
        // }

        // No. 9: Modifikasi no. 8 menggunakan foreach loop
        // System.out.println("Penonton pada baris ke-3: ");
        // for (String i : penonton[2]) {
        // System.out.println(i);
        // }

        // No. 10: Modifikasi no. 9 untuk menampilkan nama penonton tiap baris
        // (String.join())
        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " +
                    String.join(", ", penonton[i]));
        }
    }
}