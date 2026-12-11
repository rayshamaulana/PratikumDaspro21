package Tugas;

import java.util.Scanner;

public class Internet21 {

    public static double hitungRataRata(double[] hasil, int gagal) {
        double total, rata;
        int jumlahBerhasil, i;

        jumlahBerhasil = 5 - gagal;

        if (jumlahBerhasil == 0) {
            rata = 0;
        } else {
            total = 0;
            for (i = 0; i < 5; i++) {
                total = total + hasil[i];
            }
            rata = total / jumlahBerhasil;
        }
        return rata;
    }

    public static String tentukanStatus(double rata) {
        String status;

        if (rata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner raysha = new Scanner(System.in);

        double[] hasil = new double[5];
        int i, gagal;
        double rata;
        String status;

        gagal = 0;

        for (i = 0; i < 5; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = raysha.nextDouble();
        }

        for (i = 0; i < 5; i++) {
            if (hasil[i] == 0) {
                gagal = gagal + 1;
            }
        }

        rata = hitungRataRata(hasil, gagal);
        status = tentukanStatus(rata);

        System.out.println("Jumlah uji gagal       : " + gagal);
        System.out.println("Rata-rata uji berhasil : " + rata + " Mbps");
        System.out.println("Status                 : " + status);

        raysha.close();
    }
}