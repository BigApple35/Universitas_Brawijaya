import java.util.Scanner;

public class PenjumlahanArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] array1 = new int[n];
        int[] array2 = new int[n];
        int[] hasil = new int[n];


        System.out.println("Masukkan elemen array pertama:");
        for (int i = 0; i < n; i++) {
            array1[i] = input.nextInt();
        }

        System.out.println("Masukkan elemen array kedua:");
        for (int i = 0; i < n; i++) {
            array2[i] = input.nextInt();
        }


        for (int i = 0; i < n; i++) {
            hasil[i] = array1[i] + array2[i];
        }


        System.out.println("Hasil penjumlahan array:");
        for (int i = 0; i < n; i++) {
            System.out.print(hasil[i] + " ");
        }
    }
}
