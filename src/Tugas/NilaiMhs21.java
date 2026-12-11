package Tugas;

import java.util.Scanner;

public class NilaiMhs21 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double NA;

        NA = 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
        return NA;
    }

    public static String tentukanStatus(double NA) {
        String status;

        if (NA > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner raysha = new Scanner(System.in);

        String nama;
        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas, rataTugas, NA;
        String status;
        int i;
        int jumlahMhs, jumlahLulus, jumlahTidakLulus;
        char lagi;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahTidakLulus = 0;

        do {
            System.out.print("Nama mahasiswa: ");
            nama = raysha.next();

            do {
                System.out.print("Nilai Kuis: ");
                kuis = raysha.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS: ");
                uts = raysha.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS: ");
                uas = raysha.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            totalTugas = 0;
            for (i = 0; i < 5; i++) {
                do {
                    System.out.print("Nilai Tugas ke-" + (i + 1) + ": ");
                    tugas[i] = raysha.nextDouble();
                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas = totalTugas + tugas[i];
            }
            rataTugas = totalTugas / 5;

            NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(NA);
            System.out.println(nama + " | NA: " + Math.round(NA * 100) / 100.0 + " | " + status);

            jumlahMhs = jumlahMhs + 1;
            if (status.equals("LULUS")) {
                jumlahLulus = jumlahLulus + 1;
            } else {
                jumlahTidakLulus = jumlahTidakLulus + 1;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = raysha.next().charAt(0);
            System.out.println();
        } while (lagi == 'y');

        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        raysha.close();
    }
}