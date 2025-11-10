package filkommart;

import java.util.Scanner;

class Barang {
    String nama;
    int harga;
    int jumlah;

    Barang(String nama, int harga, int jumlah){
        this.nama = nama;
        this.harga = harga;
        this.jumlah = jumlah;
    }
    
    int hitungtotal(){
        return harga*jumlah;
    }

    void tampilkaninfo(){
        System.out.println(nama + ": " + hitungtotal());
    }
}
