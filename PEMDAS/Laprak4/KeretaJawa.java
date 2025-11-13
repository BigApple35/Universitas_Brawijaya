package PEMDAS.Laprak4;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class KeretaJawa {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Object[][] dataKereta = {
            {"Ekonomi", 50000, "Tidak Ada", "Tidak Ada", 0.02},
            {"Bisnis", 100000, "Ada", "Tidak Ada", 0.05},
            {"Eksekutif", 200000, "Ada", "Ada", 0.07},
            {"Pariwisata", 300000, "Ada", "Ada", 0.10}
        };

        ArrayList<Object[]> daftarPesanan = new ArrayList<>();

        while (true) {
            System.out.println("\nPilihan menunya adalah:");
            System.out.println("1. Melihat Daftar Kereta Api");
            System.out.println("2. Melihat Daftar Kereta Api yang ada AC");
            System.out.println("3. Melihat Daftar Kereta Api yang ada Colokan");
            System.out.println("4. Memesan Tiket Kereta Api");
            System.out.println("5. Melihat Pesanan Tiket");
            System.out.println("0. Keluar");
            System.out.print("Masukkan nilai: ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine(); 

                switch (pilihan) {
                    case 1: {
                        System.out.println("\n=======================================================");
                        System.out.printf("%-55s\n", "             DAFTAR SEMUA KERETA API");
                        System.out.println("=======================================================");
                        System.out.printf("%-4s | %-12s | %-15s | %-5s | %-7s\n", "No", "Jenis", "Harga", "AC", "Colokan");
                        System.out.println("-------------------------------------------------------");
                        for (int i = 0; i < dataKereta.length; i++) {
                            Object[] k = dataKereta[i];
                            String hargaFormat = String.format("Rp%,d", (int) k[1]).replace(",", ".");
                            System.out.printf("%-4d | %-12s | %-15s | %-5s | %-7s\n",
                                    (i + 1), k[0], hargaFormat, k[2], k[3]);
                        }
                        System.out.println("=======================================================");
                        break;
                    }
                    case 2: {
                        List<Object[]> keretaAc = new ArrayList<>();
                        for (Object[] k : dataKereta) {
                            if (k[2].equals("Ada")) {
                                keretaAc.add(k);
                            }
                        }
                        System.out.println("\n=======================================================");
                        System.out.printf("%-55s\n", "            DAFTAR KERETA DENGAN AC");
                        System.out.println("=======================================================");
                        System.out.printf("%-4s | %-12s | %-15s | %-5s | %-7s\n", "No", "Jenis", "Harga", "AC", "Colokan");
                        System.out.println("-------------------------------------------------------");
                        for (int i = 0; i < keretaAc.size(); i++) {
                            Object[] k = keretaAc.get(i);
                            String hargaFormat = String.format("Rp%,d", (int) k[1]).replace(",", ".");
                            System.out.printf("%-4d | %-12s | %-15s | %-5s | %-7s\n",
                                    (i + 1), k[0], hargaFormat, k[2], k[3]);
                        }
                        System.out.println("=======================================================");
                        break;
                    }
                    case 3: {
                        List<Object[]> keretaColokan = new ArrayList<>();
                        for (Object[] k : dataKereta) {
                            if (k[3].equals("Ada")) {
                                keretaColokan.add(k);
                            }
                        }
                        System.out.println("\n=======================================================");
                        System.out.printf("%-55s\n", "          DAFTAR KERETA DENGAN COLOKAN");
                        System.out.println("=======================================================");
                        System.out.printf("%-4s | %-12s | %-15s | %-5s | %-7s\n", "No", "Jenis", "Harga", "AC", "Colokan");
                        System.out.println("-------------------------------------------------------");
                        for (int i = 0; i < keretaColokan.size(); i++) {
                            Object[] k = keretaColokan.get(i);
                            String hargaFormat = String.format("Rp%,d", (int) k[1]).replace(",", ".");
                            System.out.printf("%-4d | %-12s | %-15s | %-5s | %-7s\n",
                                    (i + 1), k[0], hargaFormat, k[2], k[3]);
                        }
                        System.out.println("=======================================================");
                        break;
                    }
                    case 4: {
                        System.out.println("\n=======================================================");
                        System.out.printf("%-55s\n", "           PILIH KERETA UNTUK DIPESAN");
                        System.out.println("=======================================================");
                        System.out.printf("%-4s | %-12s | %-15s | %-5s | %-7s\n", "No", "Jenis", "Harga", "AC", "Colokan");
                        System.out.println("-------------------------------------------------------");
                        for (int i = 0; i < dataKereta.length; i++) {
                            Object[] k = dataKereta[i];
                            String hargaFormat = String.format("Rp%,d", (int) k[1]).replace(",", ".");
                            System.out.printf("%-4d | %-12s | %-15s | %-5s | %-7s\n",
                                    (i + 1), k[0], hargaFormat, k[2], k[3]);
                        }
                        System.out.println("=======================================================");
                        
                        System.out.print("Pilih nomor kereta (1-4): ");
                        int nomorKereta = scanner.nextInt();
                        if (nomorKereta >= 1 && nomorKereta <= dataKereta.length) {
                            Object[] keretaDipesan = dataKereta[nomorKereta - 1];
                            System.out.print("Masukkan jumlah tiket: ");
                            int jumlahTiket = scanner.nextInt();

                            int harga = (int) keretaDipesan[1];
                            double diskonRate = (double) keretaDipesan[4];
                            
                            double subtotal = (double) harga * jumlahTiket;
                            double totalDiskon = subtotal * diskonRate;
                            double totalBayar = subtotal - totalDiskon;

                            Object[] pesananBaru = {keretaDipesan[0], jumlahTiket, totalBayar};
                            daftarPesanan.add(pesananBaru);
                            
                            String totalBayarFormat = String.format("Rp%,.0f", totalBayar).replace(",", ".");
                            System.out.println("\n--- TIKET BERHASIL DIPESAN ---");
                            System.out.println("Jenis Kereta : " + keretaDipesan[0]);
                            System.out.println("Jumlah Tiket : " + jumlahTiket);
                            System.out.println("Total Bayar  : " + totalBayarFormat);
                            System.out.println("------------------------------");
                        } else {
                            System.out.println("Pilihan tidak valid.");
                        }
                        break;
                    }
                    case 5: {
                        System.out.println("\n=======================================================");
                        System.out.printf("%-55s\n", "              DAFTAR PESANAN TIKET");
                        System.out.println("=======================================================");
                        if (daftarPesanan.isEmpty()) {
                            System.out.println("Belum ada pesanan tiket.");
                        } else {
                            System.out.printf("%-4s | %-15s | %-7s | %-15s\n", "No", "Jenis Kereta", "Jumlah", "Total Bayar");
                            System.out.println("-------------------------------------------------------");
                            for (int i = 0; i < daftarPesanan.size(); i++) {
                                Object[] p = daftarPesanan.get(i);
                                String totalFormat = String.format("Rp%,.0f", (double) p[2]).replace(",", ".");
                                System.out.printf("%-4d | %-15s | %-7d | %-15s\n", (i + 1), p[0], p[1], totalFormat);
                            }
                        }
                        System.out.println("=======================================================");
                        break;
                    }
                    case 0:
                        System.out.println("\nTerima kasih telah menggunakan program ini.");
                        scanner.close();
                        return;
                    default:
                        System.out.println("\nPilihan tidak ada di menu. Silakan coba lagi.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\nInput tidak valid. Harap masukkan angka.");
                scanner.nextLine();
            }
        }
    }
}