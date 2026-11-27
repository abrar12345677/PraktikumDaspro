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

            if (!abror.hasNextInt()) {
                System.out.println("Input harus berupa angka!");
                abror.nextLine();
                continue;
            }
            menu = abror.nextInt();
            abror.nextLine();

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = abror.nextLine();

                        while (true) {
                            System.out.print("Masukkan baris (1-" + penonton.length + "): ");
                            if (!abror.hasNextInt()) {
                                System.out.println("Baris harus berupa angka!");
                                abror.nextLine();
                                continue;
                            }
                            baris = abror.nextInt();
                            abror.nextLine();
                            if (baris < 1 || baris > penonton.length) {
                                System.out.println("Baris " + baris + " tidak tersedia! Pilih 1-"
                                        + penonton.length + ".");
                            } else {
                                break;
                            }
                        }
                        while (true) {
                            System.out.print("Masukkan kolom (1-" + penonton[0].length + "): ");
                            if (!abror.hasNextInt()) {
                                System.out.println("Kolom harus berupa angka!");
                                abror.nextLine();
                                continue;
                            }
                            kolom = abror.nextInt();
                            abror.nextLine();
                            if (kolom < 1 || kolom > penonton[0].length) {
                                System.out.println("Kolom " + kolom + " tidak tersedia! Pilih 1-"
                                        + penonton[0].length + ".");
                            } else {
                                break;
                            }
                        }

                        if (penonton[baris - 1][kolom - 1] != null) {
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
                    System.out.println("\n=== DAFTAR PENONTON ===");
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