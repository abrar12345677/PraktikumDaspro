package Pertemuan15;

import java.util.Scanner;

public class Internet01 {

    static double hitungRataRata(int[] hasil, int gagal) {
        double total = 0;
        for (int i = 0; i < 5; i++) {
            if (hasil[i] != 0) {
                total = total + hasil[i];
            }
        }

        int berhasil = 5 - gagal;
        double rataHasil;
        if (berhasil == 0) {
            rataHasil = 0;
        } else {
            rataHasil = total / berhasil;
        }
        return rataHasil;
    }

    static String tentukanStatus(double rata) {
        String hasilStatus;
        if (rata >= 20) {
            hasilStatus = "LAYAK";
        } else {
            hasilStatus = "TIDAK LAYAK";
        }
        return hasilStatus;
    }

    public static void main(String[] args) {
        Scanner abror = new Scanner(System.in);
        int[] hasil = new int[5];
        int gagal = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasil[i] = abror.nextInt();
            if (hasil[i] == 0) {
                gagal++;
            }
        }

        double rata = hitungRataRata(hasil, gagal);
        String status = tentukanStatus(rata);

        System.out.println("Jumlah uji gagal : " + gagal);
        System.out.println("Rata-rata        : " + rata + " Mbps");
        System.out.println("Status           : " + status);
    }
}