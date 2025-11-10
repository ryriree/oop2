package filkommart;

import java.util.Scanner;

public class filkommart {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        
        String[] daftarnama = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
        int[] daftarharga = {55000, 10000, 56000, 15000, 2500};
        
        System.out.print("Masukkan jumlah barang yang ingin dibeli: ");
        int jumlahbarang = in.nextInt();
        in.nextLine();

        Barang[] daftarbeli = new Barang[jumlahbarang];
        int totalbelanja = 0;

        for(int i =0; i<jumlahbarang; i++){
            System.out.print("Masukkan nama barang " + (i+1) + ": ");
            String nama = in.nextLine();
            
            System.out.print("Masukkan jumlah satuan: ");
            int jml = in.nextInt();
            in.nextLine();

            int harga = 0;
            boolean temu = false;

            for(int j=0; j<daftarnama.length; j++){
                if(nama.equalsIgnoreCase(daftarnama[j])){
                    harga = daftarharga[j];
                    temu = true;
                    break;
                }

            }

            if (!temu){
                System.out.println("Barang tidak ada");
            }

            daftarbeli[i] = new Barang(nama, harga, jml);
            totalbelanja += daftarbeli[i].hitungtotal();

        }

        System.out.println("=== STRUK BELANJA FILKOMMART ===");
        for(int i=0; i<jumlahbarang; i++){
            daftarbeli[i].tampilkaninfo();
        }

        System.out.println("--------------------------");
        System.out.println("Total Belanja: " + totalbelanja);


    }
    
}
