package JobSheet09;

import java.util.Arrays;

public class ArrayBilangan07 {
    public static void main(String[] args) {

        int[] bil = new int[4];

        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        // for (int i = 0; i < bil.length; i++) {

        // Mengganti statement for-loop
        for (int i = 0; i <= 4; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);

            // Mengganti statement
            // System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));
        }

        // Modifikasi inisialisasi saat deklarasi
        // int[] bil = {5, 13, -7, 17};

        // for (int i = 0; i < bil.length; i++) {
        //     System.out.println("bil[" + i + "] = " + bil[i]);
        // }

        for (int nilai : bil) {
            System.out.println(nilai);
        }

        System.out.println(Arrays.toString(bil));
    }
}