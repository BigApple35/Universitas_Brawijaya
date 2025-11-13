import java.util.Scanner;

public class IMTCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Berat badan (kg) : ");
        double berat = sc.nextDouble();
        System.out.print("Tinggi badan (m) : ");
        double tinggi = sc.nextDouble();

        double imt = berat / (tinggi * tinggi);
        System.out.printf("IMT = %.2f ", imt);

        if (imt <= 18.5) {
            System.out.println("Termasuk kurus");
        } else if (imt <= 25) {
            System.out.println("Termasuk normal");
        } else if (imt <= 30) {
            System.out.println("Termasuk gemuk");
        } else {
            System.out.println("Termasuk kegemukan");
        }

        sc.close();
    }
}