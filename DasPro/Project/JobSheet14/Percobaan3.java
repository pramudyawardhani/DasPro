package JobSheet14;

import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    // No. 4 Laba sbg Parameter Tambahan
    // static double hitungLaba(double saldo, int tahun, double persen) {
    // if (tahun == 0) {
    // return (saldo);
    // } else {
    // return ((1 + persen / 100) * hitungLaba(saldo, tahun - 1, persen));
    // }
    // }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        // double persen;
        int tahun;

        System.out.print("Jumlah saldo awal: ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun): ");
        tahun = sc.nextInt();
        // System.out.print("Persentase laba per tahun (%): ");
        // persen = sc.nextDouble();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.print(hitungLaba(saldoAwal, tahun));

        // System.out.println(hitungLaba(saldoAwal, tahun, persen));

        sc.close();
    }
}