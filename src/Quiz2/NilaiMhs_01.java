package Quiz2;

import java.util.Scanner;

public class NilaiMhs_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double kuis,uts,uas,Tugas1,Tugas2,nilaiAkhir;
        double rataTugas = 0;
        String Status,nama;
        String Tambah;

        do {
            do {
                System.out.print("Input nama : ");
            nama = sc.nextLine();
            System.out.print("Masukkan nilai kuis : ");
            kuis = sc.nextInt();
            System.out.print("Masukkan nilai UTS : ");
            uts = sc.nextInt();
            System.out.print("Masukkan nilai UAS : ");
            uas = sc.nextInt();
            System.out.print("Masukkan nilai tugas 1 : ");
            Tugas1 = sc.nextInt();
            System.out.print("Masukkan nilai tugas 2 : ");
            Tugas2 = sc.nextInt();
            } while (Tugas1 < 0 && Tugas2 > 100);
            


            rataTugas = (Tugas1 + Tugas2) / 2;

            nilaiAkhir = (kuis * 0.35) + (uts * 0.30) + (uas * 0.20) + rataTugas;
            if (nilaiAkhir > 50) {
                Status = "Lulus";
            } else {
                Status = "Tidak Lulus";
            }

            System.out.println("Apakah ingin menambah mahasiswa? (y/t) : ");
            Tambah = sc.nextLine();

        } while (Tambah == "Y" || Tambah == "y");
     System.out.println("Nama mahasiswa : "+nama);
     System.out.println("Nilai kuis : "+kuis);
     System.out.println("Nilai UTS : "+uts);
     System.out.println("Nilai UAS : "+uas);
     System.out.println("Nilai tugas 1 : "+Tugas1);
     System.out.println("Nilai tugas 2 : "+Tugas2);
     System.out.println("Rata rata tugas : "+rataTugas);
     System.out.println("Status : "+Status);

    } 
}