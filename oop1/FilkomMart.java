package oop1;

import java.util.Scanner;

public class FilkomMart {
    public static void main(String[] args) {
        Barang barang[] = new Barang[5];
        Scanner in = new Scanner(System.in);
        for(int i=0; i<=5; i++){
            System.out.print("Masukkan nama: ");
            String _nama = in.next();
            System.out.print("Masukkan harga: ");
            Integer _harga = in.nextInt();
            System.out.print("MAsukkan jumlah: ");
            Integer jumlah = in.nextInt();

            Barang b=new Barang(); //new adalah instansiasi
            b.nama= _nama;
            b.harga = _harga;
            barang[i] = b; 

        }
    }

    void cetak(Barang[] barang) {
        for (int i=0; i<=5; i++){
            Barang b=barang[i];
            System.out.println(b.nama+" | " +b.harga+ "*" + b.jumlah);

 
        }
    }
}
