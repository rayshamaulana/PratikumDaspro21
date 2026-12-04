package Pertemuan14;
import java.util.Scanner;
public class Kafe21 {
    public static void Menu(String namaPelanggan, boolean isMember){
        System.out.println("Selamat datang, " + namaPelanggan + " ! ");

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
       public static int hitungTotalHarga21(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int jumlahMenu(){
        return 6;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
    int persen = 0;

    if (kodePromo.equals("DISKON50")) {
        persen = 50;
    } else if (kodePromo.equals("DISKON30")) {
        persen = 30;
    } else {
        System.out.println("Kode promo invalid");
    }

    if (isMember) {
        persen += 10;
    }

    return total * persen / 100;
}
    public static void main(String[] args) {
        Scanner raysha = new Scanner(System.in);
        String nama = "Andi";
        boolean member = true;

        Menu(nama, member);

        int totalBayar = 0;

        while (true) {

            System.out.print("\nMasukkan nomor menu (0 untuk selesai): ");
            int pilihanMenu = raysha.nextInt();

        if (pilihanMenu == 0) {
            break;
        }

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
            continue;
        }

        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = raysha.nextInt();

        totalBayar += hitungTotalHarga21(pilihanMenu, banyakItem);
    }

    System.out.print("Masukkan kode promo: ");
    String kodePromo = raysha.next();

    int diskon = hitungDiskon(totalBayar, kodePromo, member);
    int totalAkhir = totalBayar - diskon;

    System.out.println("\nTotal harga     : Rp" + totalBayar);
    System.out.println("Diskon          : Rp" + diskon);
    System.out.println("Total dibayar   : Rp" + totalAkhir);
    raysha.close();
    }
}