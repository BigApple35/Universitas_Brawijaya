import java.util.Scanner;

public class SOAL_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("MENU");
            System.out.println("0. KELUAR");
            System.out.println("1. HITUNG VOLUME BALOK");
            System.out.println("2. HITUNG VOLUME BOLA");
            System.out.println("3. HITUNG VOLUME KERUCUT");
            System.out.println("4. HITUNG VOLUME SILINDER");
            System.out.println("5. HITUNG VOLUME LIMAS SEGITIGA");
            System.out.print("MASUKKAN PILIHAN ANDA: ");

            pilihan = scanner.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang balok: ");
                    double panjang = scanner.nextDouble();
                    System.out.print("Masukkan lebar balok: ");
                    double lebar = scanner.nextDouble();
                    System.out.print("Masukkan tinggi balok: ");
                    double tinggi = scanner.nextDouble();
                    double volumeBalok = panjang * lebar * tinggi;
                    System.out.printf("Volume balok = %.2f\n", volumeBalok);
                    break;

                case 2:
                    System.out.print("Masukkan jari-jari bola: ");
                    double rBola = scanner.nextDouble();
                    double volumeBola = (4.0 / 3.0) * Math.PI * Math.pow(rBola, 3);
                    System.out.printf("Volume bola = %.2f\n", volumeBola);
                    break;

                case 3:
                    System.out.print("Masukkan jari-jari kerucut: ");
                    double rKerucut = scanner.nextDouble();
                    System.out.print("Masukkan tinggi kerucut: ");
                    double tKerucut = scanner.nextDouble();
                    double volumeKerucut = (1.0 / 3.0) * Math.PI * Math.pow(rKerucut, 2) * tKerucut;
                    System.out.printf("Volume kerucut = %.2f\n", volumeKerucut);
                    break;

                case 4:
                    System.out.print("Masukkan jari-jari silinder: ");
                    double rSilinder = scanner.nextDouble();
                    System.out.print("Masukkan tinggi silinder: ");
                    double tSilinder = scanner.nextDouble();
                    double volumeSilinder = Math.PI * Math.pow(rSilinder, 2) * tSilinder;
                    System.out.printf("Volume silinder = %.2f\n", volumeSilinder);
                    break;

                case 5:
                    System.out.print("Masukkan panjang alas segitiga: ");
                    double alas = scanner.nextDouble();
                    System.out.print("Masukkan tinggi alas segitiga: ");
                    double tinggiAlas = scanner.nextDouble();
                    System.out.print("Masukkan tinggi limas: ");
                    double tinggiLimas = scanner.nextDouble();
                    double luasAlas = 0.5 * alas * tinggiAlas;
                    double volumeLimas = (1.0 / 3.0) * luasAlas * tinggiLimas;
                    System.out.printf("Volume limas segitiga = %.2f\n", volumeLimas);
                    break;

                case 0:
                    System.out.println("Terima kasih telah menggunakan program ini!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid! Silakan coba lagi.");
                    break;
            }

            System.out.println();

        } while (pilihan != 0);

        scanner.close();
    }
}