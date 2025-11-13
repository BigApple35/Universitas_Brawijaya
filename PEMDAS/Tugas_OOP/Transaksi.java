package PEMDAS.Tugas_OOP;

public class Transaksi {
static String[] itemNames = {"Beras", "Gula", "Minyak Goreng", "Sabun", "Telur"};
    static int[] itemPrices = {55000, 10000, 56000, 15000, 2500};

    // Mendapatkan harga berdasarkan nama
    static int getPrice(String name) {
        for (int i = 0; i < itemNames.length; i++) {
            if (itemNames[i].equalsIgnoreCase(name)) {
                return itemPrices[i];
            }
        }
        return -1; // jika tidak ditemukan
    }
}
