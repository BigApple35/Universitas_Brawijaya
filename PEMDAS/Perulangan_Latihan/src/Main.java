import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input batas atas mulai perulangan: ");
        int batas = scanner.nextInt();
        int i = batas;
        while (i >= 1) {
            int j = 1;
            while (j <= i) {
                System.out.print(j + " ");
                j++;
            }
            System.out.println();
            i--;
        }
        scanner.close();
    }
}