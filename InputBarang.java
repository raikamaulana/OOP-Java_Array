package TugasAslab;

import java.util.Scanner;

public class InputBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // ===== Database Kecil Toko =====
        String[] dataKodeBarang = {"a001", "a002", "a003"};
        String[] dataNamaBarang = {"Buku", "Pensil", "Pulpen"};
        int[] dataHargaBarang = {3000, 4000, 5000};
        int[] dataStokBarang = {10, 15, 20};
        
        // ===== Input Jumlah Item Yang Dibeli =====
        System.out.println("TOKO SERBA ADA");
        System.out.println("**************");
        System.out.print("Masukkan Item Barang : ");
        
        // Pakai NextLine (bentuk string) lalu diparse ke integer,
        // supaya tidak ada newline yang tersisa kalau pakai nextInt
        int itemBarang = Integer.parseInt(input.nextLine());
        System.out.println();
        
        // ===== Deklarasi Array Transaksi =====
        // Disini batas dari Array berdasarkan item barang yang diinput
        String[] kodeBarang = new String[itemBarang];
        String[] namaBarang = new String[itemBarang];
        int[] harga = new int[itemBarang];
        int[] jumlahBeli = new int[itemBarang];
        int[] jumlahBayar = new int[itemBarang];
        
        int totalBayar = 0;
        
        // ===== Input Transaksi =====
        for (int i = 0; i < itemBarang; i++) {
            System.out.println("Data ke " + (i + 1));
            
            System.out.print("Masukkan kode        : ");
            String inputKode = input.nextLine();
            boolean kodeSama = false;
            
            // Inner loop untuk mencari kode barang di database
            for (int j = 0; j < dataKodeBarang.length; j++) {
                // If digunakan untuk menyamakan kode yang diinput dengan kode barang di database
                if (inputKode.equalsIgnoreCase(dataKodeBarang[j])) {
                    kodeSama = true;
                    kodeBarang[i] = dataKodeBarang[j];
                    namaBarang[i] = dataNamaBarang[j];
                    harga[i] = dataHargaBarang[j];
                    
                    System.out.print("Masukkan jumlah beli : ");
                    int jumlah = Integer.parseInt(input.nextLine());
                    
                    // Validasi stok jika jumlah yang diinput melebihi stok yang ada
                    if (jumlah > dataStokBarang[j]) {
                        System.out.println("Stok tidak cukup! Sisa stok: " + dataStokBarang[j]);
                        System.out.println("Transaksi dibatalkan untuk barang " + dataNamaBarang[j]);
                        harga[i] = 0;
                        jumlahBeli[i] = 0;
                        jumlahBayar[i] = 0;
                    } else {
                        jumlahBeli[i] = jumlah;
                        jumlahBayar[i] = dataHargaBarang[j] * jumlah;
                        dataStokBarang[j] -= jumlah;
                    }
                    
                    break;
                }
            }
            
            // Jika boolean kodeSama masih false, yang mengartikan
            // kode barang per item yang diinput itu tidak ada yang sama.
            // Karena kondisi IF untuk penyamaan kode barang itu tidak true
            if (kodeSama == false) {
                System.out.println("Kode barang tidak ditemukan!");
                kodeBarang[i] = inputKode;
                namaBarang[i] = "n/A";
                harga[i] = 0;
                jumlahBeli[i] = 0;
                jumlahBayar[i] = 0;
            }
            
            totalBayar += jumlahBayar[i];
        }
        
        // ===== Output Tabel Transaksi =====
        System.out.println("\nTOKO SERBA ADA");
        System.out.println("***********************");
        // printf artinya print dengan format tertentu
        // %s untuk cetak teks, %d untuk cetak angka bulat
        // %-3s => String lebar 3 karakter, rata kiri
        // %-13s => String lebar 13 karakter, dst
        System.out.printf("%-3s %-13s %-12s %-9s %-10s %-12s\n",
                "No", "Kode Barang", "Nama Barang", "Harga", "Jml Beli", "Jml Bayar");
        System.out.println("================================================================");
        for (int i = 0; i < itemBarang; i++) {
            System.out.printf("%-4d %-13s %-12s %-10d %-10d %-12d\n",
                    (i + 1),
                    kodeBarang[i],
                    namaBarang[i],
                    harga[i],
                    jumlahBeli[i],
                    jumlahBayar[i]);
        }
        
        System.out.println("================================================================");
        System.out.printf("%-54s", "Total Bayar: ");
        System.out.println(totalBayar);
        System.out.println("================================================================");
        
        // ===== Cetak Sisa Stok =====
        System.out.println("\n******************************");
        System.out.println("Sisa Stok Barang di Toko:");
        for (int i = 0; i < dataKodeBarang.length; i++) {
            System.out.println(dataKodeBarang[i] + " (" + dataNamaBarang[i] + ") : " + dataStokBarang[i] + " tersisa");
        }
        
        // Scanner ditutup karena sudah tidak ingin input
        // supaya tidak dianggap stream input-nya masih aktif
        input.close();
    }
}
