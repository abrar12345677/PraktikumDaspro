package Pertemuan14;

import java.util.Scanner;

public class Kafe01 {
    public static void Menu(String namaPelanggan, boolean isMember) {
    }

    public static int hitungTotalHarga01(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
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
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Member? (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");

        Menu(nama, isMember);

        int totalHarga = 0;
        while (true) {
            System.out.print("\nMasukkan nomor menu (0 untuk selesai): ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item: ");
            int banyakItem = sc.nextInt();
            totalHarga += hitungTotalHarga01(pilihanMenu, banyakItem);
        }
        sc.nextLine();

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);

        System.out.println("\n===== RINCIAN PEMBAYARAN =====");
        System.out.println("Total harga      : Rp" + totalHarga);
        System.out.println("Diskon           : Rp" + diskon);
        System.out.println("Total dibayar    : Rp" + (totalHarga - diskon));
        sc.close();
    }
}
