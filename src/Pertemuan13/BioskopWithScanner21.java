package Pertemuan13;
import java.util.Scanner;

public class BioskopWithScanner21 {
  public static void main(String[] args) {
    Scanner raysha = new Scanner(System.in);
    int baris, kolom, menu;
    int terisi = 0;
    String nama, pilihan;
    String[][] penonton = new String[4][2];

    do {
      System.out.println("\n=== MENU BIOSKOP ===");
      System.out.println("1. Input data penonton");
      System.out.println("2. Tampilkan daftar penonton");
      System.out.println("3. Exit");
      System.out.print("Pilih menu: ");
      menu = raysha.nextInt();
      raysha.nextLine();

      switch (menu) {
        case 1:
          do {
            if (terisi == penonton.length * penonton[0].length) {
              System.out.println("Semua kursi sudah penuh!");
              break;
            }
            System.out.print("Masukkan nama: ");
            nama = raysha.nextLine();

            while (true) {
              System.out.print("Masukkan baris: ");
              baris = raysha.nextInt();
              System.out.print("Masukkan kolom: ");
              kolom = raysha.nextInt();
              raysha.nextLine();

              if (baris < 1 || baris > penonton.length || kolom < 1 || kolom > penonton[0].length) {
                System.out.println("Kursi tidak tersedia! " + "Baris 1-" + penonton.length + ", kolom 1-" + penonton[0].length);
              } else if (penonton[baris - 1][kolom - 1] != null) {
                System.out.println("Kursi sudah terisi! " + "Pilih kursi lain.");
              } else {
                break;
              }
            }

            penonton[baris - 1][kolom - 1] = nama;
            terisi++;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = raysha.nextLine();
          } while (!pilihan.equalsIgnoreCase("n"));
          break;

        case 2:
          System.out.println("Daftar penonton:");
          for (int i = 0; i < penonton.length; i++) {
            System.out.print("Baris " + (i + 1) + ": ");
            for (int j = 0; j < penonton[i].length; j++) {
              if (penonton[i][j] == null) {
                System.out.print("***\t");
              } else {
                System.out.print(penonton[i][j] + "\t");
              }
            }
            System.out.println();
          }
          break;

        case 3:
          System.out.println("Program selesai.");
          break;

        default:
          System.out.println("Menu tidak tersedia!");
      }
    } while (menu != 3);
    raysha.close();
  }
}