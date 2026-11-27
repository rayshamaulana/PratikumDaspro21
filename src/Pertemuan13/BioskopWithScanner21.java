package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner21 {
    public static void main(String[] args) {
        Scanner raysha = new Scanner (System.in);
        int baris, kolom;
        String nama,pilihan;
        String[][]penonton = new String [4][2];
        while (true) {
            System.out.print("Masukkan nama: ");
            nama = raysha.nextLine();
            System.out.print("Masukkan baris: ");
            baris = raysha.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = raysha.nextInt();
            raysha.nextLine();
            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = raysha.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
        raysha.close();
    }
}
