package PEMDAS.Studkas4;

import java.util.Scanner;

public class StudkasB {

    public static int[] bubbleSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] data = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan elemen ke-" + (i + 1) + ": ");
            data[i] = input.nextInt();
        }

        data = bubbleSortDescending(data);


        System.out.println("\nArray setelah diurutkan (descending):");
        for (int num : data) {
            System.out.print(num + " ");
        }
    }
}
