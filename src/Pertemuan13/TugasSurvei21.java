package Pertemuan13;
import java.util.Scanner;

public class TugasSurvei21 {
  public static void main(String[] args) {
    Scanner raysha = new Scanner(System.in);
    int[][] survei = new int[10][6];
    double totalSemua = 0;

    for (int i = 0; i < survei.length; i++) {
      System.out.println("\nResponden ke-" + (i + 1));

      for (int j = 0; j < survei[i].length; j++) {
        do {
          System.out.print("Pertanyaan " + (j + 1) + " (1-5): ");
          survei[i][j] = raysha.nextInt();

          if (survei[i][j] < 1 || survei[i][j] > 5) {
            System.out.println("Jawaban harus 1 sampai 5!");
          }
        } while (survei[i][j] < 1 || survei[i][j] > 5);
      }
    }

    System.out.println("\nRata-rata setiap responden:");

    for (int i = 0; i < survei.length; i++) {
      double totalResponden = 0;

      for (int j = 0; j < survei[i].length; j++) {
        totalResponden += survei[i][j];
      }

      totalSemua += totalResponden;
      System.out.printf("Responden %d: %.2f\n",
          i + 1, totalResponden / survei[i].length);
    }

    System.out.println("\nRata-rata setiap pertanyaan:");

    for (int j = 0; j < survei[0].length; j++) {
      double totalPertanyaan = 0;

      for (int i = 0; i < survei.length; i++) {
        totalPertanyaan += survei[i][j];
      }

      System.out.printf("Pertanyaan %d: %.2f\n", j + 1, totalPertanyaan / survei.length);
    }

    int jumlahJawaban = survei.length * survei[0].length;
    System.out.printf("\nRata-rata keseluruhan: %.2f\n", totalSemua / jumlahJawaban);
    raysha.close();
  }
}