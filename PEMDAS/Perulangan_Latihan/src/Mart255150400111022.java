//Daris Nur Rahmat
//255150400111022
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Mart255150400111022 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final String STORE_NAME = "";
        final String ADDRESS = "DARIS NUR RAHMAT";
        final String PHONE = "255150400111022";

        Random rand = new Random();

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH.mm");

        String date = now.format(dateFormatter);
        String time = now.format(timeFormatter);

        System.out.print("Jumlah barang yang dibeli: ");
        int itemCount = scanner.nextInt();
        scanner.nextLine();

        String[] itemNames = new String[itemCount];
        int[] quantities = new int[itemCount];
        double[] unitPrices = new double[itemCount];
        double[] totals = new double[itemCount];

        for (int i = 0; i < itemCount; i++) {
            System.out.printf("Nama Barang %d: ", i + 1);
            itemNames[i] = scanner.nextLine();
            System.out.printf("Jumlah unit barang %d: ", i + 1);
            quantities[i] = scanner.nextInt();
            System.out.printf("Harga satuan barang %d: ", i + 1);
            unitPrices[i] = scanner.nextDouble();
            scanner.nextLine();

            totals[i] = quantities[i] * unitPrices[i];
        }

        System.out.print("Nama Kasir: ");

        double subtotal = 0;
        for (double total : totals) {
            subtotal += total;
        }

        double discount = 0;
        double totalAfterDiscount = subtotal - discount;

        System.out.println("\n         " + STORE_NAME);
        System.out.println("     " + ADDRESS);
        System.out.println("     " + PHONE);
        System.out.println("===================================");
        System.out.printf("%-20s%15s%n", date, time);
        System.out.println("===================================");

        for (int i = 0; i < itemCount; i++) {
            System.out.println(itemNames[i]);
            System.out.printf(Locale.GERMANY, "%-20s%15s%n",
                    quantities[i] + "x  @" + String.format(Locale.GERMANY, "%,.0f", unitPrices[i]),
                    "Rp. " + String.format(Locale.GERMANY, "%,.0f", totals[i]));
        }

        System.out.println("===================================");
        System.out.printf(Locale.GERMANY, "%-20s%15s%n", "Total", "Rp. " + String.format(Locale.GERMANY, "%,.0f", totalAfterDiscount));
        System.out.println("===================================");
        System.out.println(" Terima Kasih Telah Berbelanja di  ");
        System.out.println("        " + ADDRESS);
    }
}