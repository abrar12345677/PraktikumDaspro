package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner01 {
    public static void main(String[] args) {
        Scanner abror = new Scanner(System.in);

        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = abror.nextLine();
            System.out.print("Masukkan baris: ");
            baris = abror.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = abror.nextInt();
            abror.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = abror.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
}
