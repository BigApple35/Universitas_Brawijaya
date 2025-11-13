package PEMDAS.Studkas4;
import java.util.Scanner;

public class StudkasA {

    public static double tambah(double a, double b) {
        return a + b;
    }

    public static double kurang(double a, double b) {
        return a - b;
    }

    public static double kali(double a, double b) {
        return a * b;
    }

    public static double bagi(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Tidak bisa dibagi dengan nol!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama: ");
        double bil1 = input.nextDouble();

        System.out.print("Masukkan bilangan kedua: ");
        double bil2 = input.nextDouble();

        System.out.print("Masukkan operasi (+, -, *, /): ");
        char operasi = input.next().charAt(0);

        double hasil = 0;

        switch (operasi) {
            case '+':
                hasil = tambah(bil1, bil2);
                break;
            case '-':
                hasil = kurang(bil1, bil2);
                break;
            case '*':
                hasil = kali(bil1, bil2);
                break;
            case '/':
                hasil = bagi(bil1, bil2);
                break;
            default:
                System.out.println("Operasi tidak dikenal!");
                return;
        }

        System.out.println("Hasil: " + hasil);
    }
}
