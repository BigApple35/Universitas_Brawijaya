import java.util.Scanner;

public class GeometryMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan, a, b, c;
        double luas, keliling;

        while(true) {
            System.out.println("Menu :");
            System.out.println("1. menghitung luas dan keliling persegi panjang");
            System.out.println("2. menghitung luas dan keliling lingkaran");
            System.out.println("3. menghitung luas dan keliling segitiga");
            System.out.println("4. keluar");
            System.out.print("Pilihan anda : ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan panjang : ");
                    a = sc.nextInt();
                    System.out.print("Masukkan lebar : ");
                    b = sc.nextInt();
                    luas = a * b;
                    keliling = 2 * (a + b);
                    System.out.printf("Luas persegi panjang : %.2f cm2\n", luas);
                    System.out.printf("Keliling persegi panjang : %.2f cm\n", keliling);
                    break;

                case 2:
                    System.out.print("Masukkan jari-jari : ");
                    a = sc.nextInt();
                    luas = 22.0/7 * a * a;
                    keliling = 2 * 22.0/7 * a;
                    System.out.printf("Luas lingkaran : %.2f cm2\n", luas);
                    System.out.printf("Keliling lingkaran : %.2f cm\n", keliling);
                    break;

                case 3:
                    System.out.print("Masukkan alas : ");
                    a = sc.nextInt();
                    System.out.print("Masukkan tinggi : ");
                    b = sc.nextInt();
                    System.out.print("Masukkan garis miring : ");
                    c = sc.nextInt();
                    keliling = a + b + c;
                    luas = 0.5 * a * b;
                    System.out.printf("Keliling segitiga : %.0f cm\n", keliling);
                    System.out.printf("Luas segitiga : %.2f cm2\n", luas);
                    break;

                case 4:
                    System.out.println("Terima kasih, program dihentikan.");
                    sc.close();
                    return;

                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
                    continue;
            }


        }
    }
}