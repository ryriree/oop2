package oop2;

import java.util.Scanner;

public class Mainclass {
    public static void main (String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("Nim Mahasiswa ");
        String nimMhs = in.next();

        System.out.println("Nama Mahasiswa ");
        String namaMhs = in.next();

        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.nim=nimMhs;
        mhs1.nama = namaMhs;

        System.out.println("Kode Mk");
        String kMk= in.next();
        System.out.println("nama Mk");
        String namaMk = in.next();

        MataKuliah mk1 = new MataKuliah();
        mk1.kode = kMk;
        mk1.nama = namaMk;

        KRS krs1 = new KRS();
        krs1.semester = "Genap";
        krs1.tahun = 2025;
        krs1.mhs = mhs1;
        krs1.addMK(mk1);
        krs1.cetak();
    }

    

}