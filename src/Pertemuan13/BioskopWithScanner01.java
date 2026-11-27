package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner01 {
    static int bacaAngka(Scanner sc, String label, int max) {
        while (true) {
            System.out.print("Masukkan " + label + " (1-" + max + "): ");
            if (!sc.hasNextInt()) {
                System.out.println(label + " harus berupa angka!");
                sc.nextLine();
                continue;
            }
            int nilai = sc.nextInt();
            sc.nextLine();
            if (nilai < 1 || nilai > max) {
                System.out.println(label + " " + nilai + " tidak tersedia! Pilih 1-" + max + ".");
            } else {
                return nilai;
            }
        }
    }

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
                            baris = bacaAngka(abror, "baris", penonton.length);
                            kolom = bacaAngka(abror, "kolom", penonton[0].length);

                            if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("PERINGATAN: Kursi baris " + baris
                                        + ", kolom " + kolom + " sudah diisi oleh "
                                        + penonton[baris - 1][kolom - 1]
                                        + ". Silakan pilih kursi lain.");
                            } else {
                                break;
                            }
                        }

                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data berhasil disimpan.");

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = abror.nextLine();

                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n=DAFTAR PENONTON=");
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