import java.util.Scanner;

public class PenggajianCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jam kerja : ");
        int jam_kerja = sc.nextInt();

        int upah, lembur, denda, total;

        if (jam_kerja > 60) {
            upah = 60 * 5000;
            lembur = (jam_kerja - 60) * 6000;
            denda = 0;
        } else if (jam_kerja >= 50) {
            upah = jam_kerja * 5000;
            lembur = 0;
            denda = 0;
        } else {
            upah = jam_kerja * 5000;
            lembur = 0;
            denda = (50 - jam_kerja) * 1000;
        }

        total = upah + lembur - denda;

        System.out.println("Upah = Rp. " + upah);
        System.out.println("Lembur= Rp. " + lembur);
        System.out.println("Denda = Rp. " + denda);
        System.out.println("Total = Rp. " + total);

        sc.close();
    }
}