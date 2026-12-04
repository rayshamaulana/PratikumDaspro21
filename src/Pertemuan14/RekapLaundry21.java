package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry21 {

    static Scanner raysha = new Scanner(System.in);

    static String[] namaLayanan = {"Cuci Kering","Cuci Setrika","Setrika Saja","Express"};

    static String[] namaHari = {"Senin", "Selasa", "Rabu","Kamis", "Jumat", "Sabtu"};

    static int[] harga = {6000, 8000, 5000, 12000};

    static void inputData(int[][] data) {

        for (int i = 0; i < data.length; i++) {

            System.out.println("\nLayanan: " + namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {

                System.out.print("Berat cucian hari "
                        + namaHari[j] + ": ");

                data[i][j] = raysha.nextInt();
            }
        }
    }

    static void tampilData(int[][] data) {

        System.out.println("\n========== REKAP DATA LAUNDRY ==========");

        System.out.printf("%-18s", "Layanan");

        for (String hari : namaHari) {
            System.out.printf("%-10s", hari);
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {

            System.out.printf("%-18s", namaLayanan[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }

            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {

        int total = 0;

        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }

        return total;
    }

    static void layananTerbesar(int[][] data) {

        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {

            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {

                indeksTerbesar = i;
            }
        }

        System.out.println("\nLayanan dengan total cucian tertinggi:");
        System.out.println("Nama layanan: " + namaLayanan[indeksTerbesar]);

        System.out.println("Total berat: " + totalPerLayanan(data, indeksTerbesar) + " kg");
    }

    static int hariTersibuk(int[][] data) {

        int indeksHari = 0;
        int totalTerbesar = 0;

        for (int j = 0; j < data[0].length; j++) {

            int totalHari = 0;

            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }

            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                indeksHari = j;
            }
        }

        return indeksHari;
    }

    static void hitungPendapatan(int[][] data) {

        int totalSemua = 0;

        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");

        for (int i = 0; i < data.length; i++) {

            int totalBerat = totalPerLayanan(data, i);

            int pendapatan = totalBerat * harga[i];

            totalSemua += pendapatan;

            System.out.println(namaLayanan[i]+ " = Rp " + pendapatan);
        }

        System.out.println("----------------------------------------");
        System.out.println("Total pendapatan = Rp " + totalSemua);
    }

    public static void main(String[] args) {

        int[][] data = new int[4][6];

        System.out.println("===== PROGRAM REKAP LAUNDRY =====");

        inputData(data);

        tampilData(data);

        System.out.println("\n===== TOTAL BERAT PER LAYANAN =====");

        for (int i = 0; i < data.length; i++) {

            System.out.println(namaLayanan[i] + " = " + totalPerLayanan(data, i) + " kg");
        }

        layananTerbesar(data);

        int hari = hariTersibuk(data);

        System.out.println("\nHari tersibuk adalah " + namaHari[hari]);

        hitungPendapatan(data);

        raysha.close();
    }
}