import java.util.Scanner;
public class KonversiNilai255150400111022 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan nilai angka: ");
        double nilai = scanner.nextDouble();

        String nilaiHuruf;

        if (nilai >= 80) {
            nilaiHuruf = "A";
        } else if (nilai > 74.9) {
            nilaiHuruf = "B+";
        } else if (nilai >= 70) {
            nilaiHuruf = "B";
        } else if (nilai > 64.9) {
            nilaiHuruf = "C+";
        } else if (nilai >= 60) {
            nilaiHuruf = "C";
        } else if (nilai > 54.9) {
            nilaiHuruf = "D+";
        } else if (nilai >= 40) {
            nilaiHuruf = "D";
        } else {
            nilaiHuruf = "E";
        }

        System.out.println("Hasil konversi nilai huruf: " + nilaiHuruf);

        scanner.close();

    }
}