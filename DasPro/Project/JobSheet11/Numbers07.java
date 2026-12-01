package JobSheet11;

public class Numbers07 {
    public static void main(String[] args) {
        // Langkah 2: Deklarasi dan instansiasi array bertipe jagged
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        // Langkah 3: Tampilkan isi setiap baris
        // for (int i = 0; i < myNumbers.length; i++) {
        // System.out.println(Arrays.toString(myNumbers[i]));

        // No. 2: Menampilkan hashcode
        // System.out.println(Arrays.toString(myNumbers));

        // No. 3: deeptToString
        // System.out.println(Arrays.deepToString(myNumbers));

        // No. 5:
        // System.out.println("Panjang baris ke-" + (i + 1) + ": " +
        // myNumbers[i].length);

        // No. 7: Mengganti baris 0 dengan array baru
        myNumbers[0] = new int[7];
        System.out.println(myNumbers.length);
        System.out.println(myNumbers[0].length);

        // Diskusi No. 1: Salinan referensi
        // int[][] salinan = myNumbers;
        // salinan[0][0] = 99;
        // System.out.println(myNumbers[0][0]); // 99 (ikut berubah)

        // // Diskusi No. 2: Deep Copy
        // int[][] deep = new int[myNumbers.length][];
        // for (int i = 0; i < myNumbers.length; i++) {
        //     deep[i] = Arrays.copyOf(myNumbers[i], myNumbers[i].length);
        // }
        // deep[0][0] = 5;
        // System.out.println(myNumbers[0][0]); // tetap 99 (tidak ikut berubah)

        // int[][] kloning = myNumbers.clone(); // shallow copy
        // kloning[0][0] = 77;
        // System.out.println(myNumbers[0][0]); // 77 (ikut berubah!)
    }
}