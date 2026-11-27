package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner01 {
    public static void main(String[] args) {
        Scanner abror = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            menu = abror.nextInt();
            abror.nextLine();

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = abror.nextLine();
                        System.out.print("Masukkan baris: ");
                        baris = abror.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = abror.nextInt();
                        abror.nextLine();

                        if (baris < 1 || baris > 4 || kolom < 1 || kolom > 2) {
                            System.out.println("Baris (1-4) atau kolom (1-2) tidak valid!");
                        } else if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi oleh "
                                    + penonton[baris - 1][kolom - 1] + "!");
                        } else {
                            penonton[baris - 1][kolom - 1] = nama;
                            System.out.println("Data berhasil disimpan.");
                        }

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = abror.nextLine();

                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\nDAFTAR PENONTON");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.println("Baris " + (i + 1) + ", Kolom " + (j + 1) + ": " + isi);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih!");
                    abror.close();
                    return;

                default:
                    System.out.println("Menu tidak tersedia, pilih 1-3.");
            }
        }
    }
}