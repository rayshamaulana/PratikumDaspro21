package Pertemuan14;

import java.util.Scanner;

public class HitungBalok21 {
    public static void main(String[] args) {
        Scanner raysha = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan panjang : ");
        p = raysha.nextInt();

        System.out.print("Masukkan lebar : ");
        l = raysha.nextInt();

        System.out.print("Masukkan tinggi : ");
        t = raysha.nextInt();
        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        raysha.close();
    }
}