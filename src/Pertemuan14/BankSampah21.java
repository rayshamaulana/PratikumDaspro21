package Pertemuan14;

import java.util.Scanner;

public class BankSampah21 {

    static double[] inputSetoran(int n) {
        Scanner raysha = new Scanner(System.in);

        double[] setoran = new double[n];
        
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-"
                    + (i + 1) + " (kg): ");

            setoran[i] = raysha.nextDouble();
        }

        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n===== DATA SETORAN NASABAH =====");

        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1)
                    + " : " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;

        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }

        return total;
    }

    static double hitungSaldo(double berat, double harga) {
        return berat * harga;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeksTerbesar = 0;

        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeksTerbesar]) {
                indeksTerbesar = i;
            }
        }

        return indeksTerbesar;
    }

    public static void main(String[] args) {

        Scanner raysha = new Scanner(System.in);

        double hargaPerKg = 3000;

        System.out.print("Masukkan jumlah nasabah: ");
        int n = raysha.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            raysha.close();
            return;
        }

        double[] dataSetoran = inputSetoran(n);

        tampilSetoran(dataSetoran);

        double total = totalSetoran(dataSetoran);

        System.out.println("\n===== HASIL PERHITUNGAN =====");
        System.out.println("Total seluruh setoran: " + total + " kg");

        System.out.println("\n===== SALDO NASABAH =====");

        for (int i = 0; i < dataSetoran.length; i++) {

            double saldo = hitungSaldo(dataSetoran[i], hargaPerKg);

            System.out.println("Saldo nasabah ke-" + (i + 1) + " : Rp " + saldo);
        }

        int indeks = nasabahTerbanyak(dataSetoran);

        System.out.println("\n===== SETORAN TERBANYAK =====");
        System.out.println("Nasabah ke-" + (indeks + 1));
        System.out.println("Berat setoran: " + dataSetoran[indeks] + " kg");

        raysha.close();
    }
}