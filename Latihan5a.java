import java.util.Scanner;

public class Latihan5a {
    public static void main(String[] args) {
        Scanner hi = new Scanner(System.in);    

        String[] barang = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
        int[] harga = {55000, 10000, 56000, 15000, 2500};

        System.out.println("SELAMAT DATANG DI FILKOM MART!");
        System.out.print("Masukkan jumlah jenis barang yang dibeli: ");
        int n = hi.nextInt();
        hi.nextLine();

        String[] namaBeli = new String[n];
        int[] jumlahBeli = new int[n];
        int[] totalBeli = new int[n];

        int grandTotal = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("\nMasukkan nama barang: ");
            String nama = hi.nextLine();

            System.out.print("Masukkan jumlah: ");
            int jumlah = hi.nextInt();
            hi.nextLine();

            int subtotal = 0;
            boolean ditemukan = false;

            for (int j = 0; j < barang.length; j++) {
                if (barang[j].equalsIgnoreCase(nama)) {
                    subtotal = harga[j] * jumlah;
                    grandTotal += subtotal;
                    ditemukan = true;
                    break;
                }
            }

            namaBeli[i] = nama;
            jumlahBeli[i] = jumlah;
            totalBeli[i] = subtotal;

            if (!ditemukan) {
                System.out.println("Barang \"" + nama + "\" tidak ada di daftar, harga dianggap Rp0");
            }
        }

        System.out.println("\n=========== NOTA BELANJA ===========");
        System.out.printf("%-15s %-10s %-10s\n", "Nama Barang", "Jumlah", "Subtotal");
        System.out.println("------------------------------------");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s %-10d Rp%-10d\n", namaBeli[i], jumlahBeli[i], totalBeli[i]);
        }

        System.out.println("------------------------------------");
        System.out.printf("%-15s %-10s Rp%-10d\n", "TOTAL", "", grandTotal);
        System.out.println("====================================");

        hi.close();
    }
}
