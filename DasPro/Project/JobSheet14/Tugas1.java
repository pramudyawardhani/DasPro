package JobSheet14;

import java.util.Scanner;

public class Tugas1 {

    static int jumlahGanjilRekursif(int n) {
        if (n == 0) { // Base case
            return 0;
        } else { // Recursion call
            return (2 * n - 1) + jumlahGanjilRekursif(n - 1);
        }
    }

    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + (2 * i - 1);
        }
        return total;
    }

    static void cetakDeret(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(2 * i - 1);
            if (i < n) {
                System.out.print(" + ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        int hasilRekursif = jumlahGanjilRekursif(n);
        int hasilIteratif = jumlahGanjilIteratif(n);

        System.out.println();
        System.out.println("Rekursif:");
        cetakDeret(n);
        System.out.println(" = " + hasilRekursif);

        System.out.println();
        System.out.println("Iteratif:");
        cetakDeret(n);
        System.out.println(" = " + hasilIteratif);

        sc.close();
    }
}