package Tugas;

import java.util.Scanner;

public class Pegawai_21 {

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int maks, k;

        maks = jamPegawai[0];
        for (k = 1; k < 5; k++) {
            if (jamPegawai[k] > maks) {
                maks = jamPegawai[k];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int totalJam) {
        String status;

        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner raysha = new Scanner(System.in);

        int jumlahPegawai, i, j;
        int total, terbanyak, hariTertinggi;
        int[] totalHari = new int[5];
        String status;

        System.out.print("Jumlah pegawai: ");
        jumlahPegawai = raysha.nextInt();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];

        for (i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = raysha.next();

            for (j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jam[i][j] = raysha.nextInt();

                while (jam[i][j] < 0 || jam[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jam[i][j] = raysha.nextInt();
                }
            }
        }

        for (i = 0; i < jumlahPegawai; i++) {
            total = 0;
            for (j = 0; j < 5; j++) {
                total = total + jam[i][j];
                totalHari[j] = totalHari[j] + jam[i][j];
            }
            terbanyak = cariJamTerbanyak(jam[i]);
            status = tentukanStatusLembur(total);

            System.out.println(nama[i] + " | total: " + total + " | terbanyak: " + terbanyak + " | " + status);
        }

        hariTertinggi = 0;
        for (j = 0; j < 5; j++) {
            System.out.println("Total hari " + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari " + (hariTertinggi + 1));

        raysha.close();
    }
}