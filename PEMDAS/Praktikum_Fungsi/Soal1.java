package PEMDAS.Praktikum_Fungsi;

import java.util.Scanner;

public class Soal1 {

    public static int faktorial(int num) {
        if (num == 0 || num == 1) {
            return 1;
        } else {
            return num * faktorial(num - 1);
        }
    }
    public static int hitungKombinasi(int n, int r) {
        return faktorial(n) / (faktorial(r) * faktorial(n - r));
    }
    public static int hitungPermutasian(int n, int r) {
        return faktorial(n) / faktorial(n - r);
    }

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("Menu:");
            System.out.println("1. Hitung Kombinasi (nCr)");
            System.out.println("2. Hitung Permutasian (nPr)");
            System.out.println("3. Keluar");
            System.out.print("Pilih opsi (1-3): ");
            Scanner input = new Scanner(System.in);
            pilihan = input.nextInt();


            Scanner scanner = new Scanner(System.in);
            System.out.print("Masukkan nilai n: ");
            int n = scanner.nextInt();
            System.out.print("Masukkan nilai r: ");
            int r = scanner.nextInt();

            if (pilihan == 3) {
                System.out.println("Terima kasih telah menggunakan program ini.");
                break;
            }

            if (pilihan == 1) {
                int kombinasi = hitungKombinasi(n, r);
                System.out.println("           n       ");
                System.out.println("nCr  = --------- = ");
                System.out.println("        r!(n-r)!   ");
                System.out.println("Hasil Kombinasi (nCr) dari " + n + " dan " + r + " adalah: " + kombinasi);
            } else if (pilihan == 2) {
                int permutasian = hitungPermutasian(n, r);
                System.out.println("           n       ");
                System.out.println("nPr  = --------- = ");
                System.out.println("         (n-r)!    ");
                System.out.println("Hasil Permutasian (nPr) dari " + n + " dan " + r + " adalah: " + permutasian);
            } else {
                System.out.println("Opsi tidak valid. Silakan coba lagi.");
            }
            System.out.println();
        }while (pilihan != 3);

    }

}
