package Pertemuan15;

import java.util.Scanner;

public class Pegawai_01 {

    static int cariJamTerbanyak(int[] jamPegawai) {
        int maks = jamPegawai[0];
        for (int k = 1; k < 5; k++) {
            if (jamPegawai[k] > maks) {
                maks = jamPegawai[k];
            }
        }
        return maks;
    }

    static String tentukanStatusLembur(int total) {
        String hasilStatus;
        if (total > 40) {
            hasilStatus = "LEMBUR";
        } else {
            hasilStatus = "TIDAK LEMBUR";
        }
        return hasilStatus;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jam = new int[jumlahPegawai][5];
        int[] totalHari = new int[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            nama[i] = sc.nextLine();

            int j = 0;
            while (j < 5) {
                System.out.print("Jam kerja hari ke-" + (j + 1) + ": ");
                jam[i][j] = sc.nextInt();
                if (jam[i][j] >= 0 && jam[i][j] <= 12) {
                    j++;
                } else {
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total = total + jam[i][j];
                totalHari[j] = totalHari[j] + jam[i][j];
            }

            int terbanyak = cariJamTerbanyak(jam[i]);
            String status = tentukanStatusLembur(total);
            System.out.println(nama[i] + " | Jam terbanyak: " + terbanyak + " | " + status);
        }

        System.out.println("\n=== Total Jam per Hari ===");
        int hariTertinggi = 1;
        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-" + (j + 1) + ": " + totalHari[j]);
            if (totalHari[j] > totalHari[hariTertinggi - 1]) {
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari dengan total tertinggi: hari ke-" + hariTertinggi);
    }
}