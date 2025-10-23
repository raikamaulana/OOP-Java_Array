package TugasAslab;

import java.util.Scanner;

public class InputBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("TOKO SERBA ADA");
        System.out.println("**************");
        System.out.print("Masukkan Item Barang : ");
        int itemBarang = input.nextInt();
        
        String kodeBarang;
        int jumBarang;
        
        for (int i = 0; i <= itemBarang; i++) {
            System.out.println("Data ke " + (i+1));
            System.out.print("Masukkan kode        : ");
            kodeBarang = input.next();
            System.out.print("Masukkan jumlah beli : ");
            jumBarang = input.nextInt();
        }
        
        System.out.println("TOKO SERBA ADA");
        System.out.println("***********************");
        System.out.println("No  | Kode Barang  | Nama Barang    | Harga   | Jml Beli | Jml Bayar ");
        for (int i = 0; i <= itemBarang; i++) {
            System.out.println((i+1 + "   "));
        }
        
        
        input.close();
    }
}
