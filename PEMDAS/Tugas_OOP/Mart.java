package PEMDAS.Tugas_OOP;

import java.util.Scanner;

public class Mart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Daftar barang Filkom Mart (nama + harga)
        String[] itemNames = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
        int[] itemPrices = {55000, 10000, 56000, 15000, 2500};

        System.out.print("Jumlah barang yang dibeli? ");
        int n = sc.nextInt();
        sc.nextLine();

        Item[] cart = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama Barang " + (i + 1) + " : ");
            String name = sc.nextLine();

            // Cari harga berdasarkan nama
            int price = -1;
            for (int j = 0; j < itemNames.length; j++) {
                if (itemNames[j].equalsIgnoreCase(name)) {
                    price = itemPrices[j];
                    break;
                }
            }

            if (price == -1) {
                System.out.println("Barang tidak tersedia! Coba lagi.");
                i--; // ulang input
                continue;
            }

            System.out.print("Jumlah Barang " + (i + 1) + " : ");
            int qty = sc.nextInt();
            sc.nextLine();

            cart[i] = new Item(name, qty, price);
        }

        // OUTPUT STRUK
        System.out.println("\n===== STRUK PEMBELIAN FILKOM MART =====");
        int grandTotal = 0;

        for (Item item : cart) {
            int total = item.getTotal();
            System.out.println(item.name + " x " + item.quantity + " = Rp " + total);
            grandTotal += total;
        }

        System.out.println("----------------------------------------");
        System.out.println("Total Bayar : Rp " + grandTotal);
    }
}
