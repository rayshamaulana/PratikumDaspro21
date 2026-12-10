package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry21 {

    static Scanner raysha = new Scanner(System.in);

    static void inputLayanan(String[] nama, int[] harga) {

        for (int i = 0; i < nama.length; i++) {

            System.out.println("\nLayanan ke-" + (i + 1));

            System.out.print("Masukkan nama layanan: ");
            nama[i] = raysha.nextLine();

            System.out.print("Masukkan harga per kg: ");
            harga[i] = raysha.nextInt();
            raysha.nextLine();
        }
    }

    static void inputData(int[][] data, String[] nama) {

        for (int i = 0; i < data.length; i++) {

            System.out.println("\nLayanan: " + nama[i]);

            for (int j = 0; j < data[i].length; j++) {

                System.out.print("Berat cucian Hari ke-"
                        + (j + 1) + ": ");

                data[i][j] = raysha.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] nama) {

        System.out.println("\n========== REKAP DATA LAUNDRY ==========");

        System.out.printf("%-20s", "Nama Layanan");

        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%-12s", "Hari ke-" + (j + 1));
        }

        System.out.println();

        for (int i = 0; i < data.length; i++) {

            System.out.printf("%-20s", nama[i]);

            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-12d", data[i][j]);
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

    static void layananTerbesar(int[][] data, String[] nama) {

        int indeksTerbesar = 0;

        for (int i = 1; i < data.length; i++) {

            if (totalPerLayanan(data, i) > totalPerLayanan(data, indeksTerbesar)) {

                indeksTerbesar = i;
            }
        }

        System.out.println("\nLayanan dengan total cucian tertinggi:");
        System.out.println("Nama layanan: " + nama[indeksTerbesar]);

        System.out.println("Total berat: "
                + totalPerLayanan(data, indeksTerbesar) + " kg");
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

    static void hitungPendapatan(int[][] data,
            String[] nama,
            int[] harga) {

        int totalSemua = 0;

        System.out.println("\n========== PENDAPATAN LAUNDRY ==========");

        for (int i = 0; i < data.length; i++) {

            int totalBerat = totalPerLayanan(data, i);

            int pendapatan = totalBerat * harga[i];

            totalSemua += pendapatan;

            System.out.println(nama[i] + " = Rp " + pendapatan);
        }

        System.out.println("----------------------------------------");
        System.out.println("Total pendapatan = Rp " + totalSemua);
    }

    public static void main(String[] args) {

        System.out.println("===== PROGRAM REKAP LAUNDRY =====");

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = raysha.nextInt();

        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = raysha.nextInt();

        raysha.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan hari harus lebih dari 0.");
            raysha.close();
            return;
        }

        String[] nama = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];

        int[][] data = new int[jumlahLayanan][jumlahHari];

        inputLayanan(nama, harga);
        inputData(data, nama);

        tampilData(data, nama);

        System.out.println("\n===== TOTAL BERAT PER LAYANAN =====");

        for (int i = 0; i < jumlahLayanan; i++) {

            System.out.println(nama[i] + " = "
                    + totalPerLayanan(data, i) + " kg");
        }

        layananTerbesar(data, nama);

        int hari = hariTersibuk(data);

        System.out.println("\nHari tersibuk adalah Hari ke-" + (hari + 1));

        hitungPendapatan(data, nama, harga);

        raysha.close();
    }
}