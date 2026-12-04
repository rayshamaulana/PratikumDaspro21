package Pertemuan14;
import java.util.Scanner;
public class Kafe21 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung){
        System.out.println("Selamat datang, " + namaPelanggan + " ! ");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >=14 && jamKunjung <=16) {
            System.out.println("Happy Hour ! Diskon 20% untuk semua minuman");
        }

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
    public static int jumlahMenu(){
        return 6;
    }
    public static void main(String[] args) {
        Scanner raysha = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = raysha.nextLine();

        System.out.print("Apakah member? (y/n): ");
        char status = raysha.next().charAt(0);

        System.out.print("Masukkan jam kunjung: ");
        int jam = raysha.nextInt();

        boolean member = (status == 'y' || status == 'Y');

        Menu(nama, member, jam);
        System.out.println("Jumlah menu yang tersedia : " + jumlahMenu());
        
        raysha.close();
    }
}