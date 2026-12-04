package Pertemuan14;

import java.util.Scanner;

public class TabungKerucut21 {

    static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }

    static double volumeTabung(double r, double t) {
        double luas = luasLingkaran(r);
        return luas * t;
    }

    static double luasPermukaanTabung(double r, double t) {
        return 2 * Math.PI * r * (r + t);
    }

    static double volumeKerucut(double r, double t) {
        double volume = volumeTabung(r, t);
        return volume / 3;
    }

    public static void main(String[] args) {

        Scanner raysha = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU BANGUN RUANG =====");
            System.out.println("1. Luas Lingkaran");
            System.out.println("2. Volume Tabung");
            System.out.println("3. Luas Permukaan Tabung");
            System.out.println("4. Volume Kerucut");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = raysha.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {

                System.out.print("Masukkan jari-jari: ");
                double r = raysha.nextDouble();

                if (r <= 0) {
                    System.out.println("Jari-jari harus lebih dari 0!");
                    continue;
                }

                double hasil = 0;

                switch (pilihan) {

                    case 1:
                        hasil = luasLingkaran(r);
                        System.out.println("Luas Lingkaran = "
                                + hasil);
                        break;

                    case 2:
                        System.out.print("Masukkan tinggi: ");
                        double t1 = raysha.nextDouble();

                        if (t1 <= 0) {
                            System.out.println("Tinggi harus lebih dari 0!");
                            break;
                        }

                        hasil = volumeTabung(r, t1);
                        System.out.println("Volume Tabung = "
                                + hasil);
                        break;

                    case 3:
                        System.out.print("Masukkan tinggi: ");
                        double t2 = raysha.nextDouble();

                        if (t2 <= 0) {
                            System.out.println("Tinggi harus lebih dari 0!");
                            break;
                        }

                        hasil = luasPermukaanTabung(r, t2);
                        System.out.println("Luas Permukaan Tabung = "
                                + hasil);
                        break;

                    case 4:
                        System.out.print("Masukkan tinggi: ");
                        double t3 = raysha.nextDouble();

                        if (t3 <= 0) {
                            System.out.println("Tinggi harus lebih dari 0!");
                            break;
                        }

                        hasil = volumeKerucut(r, t3);
                        System.out.println("Volume Kerucut = "
                                + hasil);
                        break;
                }

            } else if (pilihan == 0) {
                System.out.println("Program selesai. Terima kasih!");

            } else {
                System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 0);

        raysha.close();
    }
}
