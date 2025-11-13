import java.util.Scanner;

public class GenapPertama {
    public static void main(String[] args) {
        System.out.println("Input batas atas mulai perulangan: ");
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int count = 0;
        int num = 1;
        while (count < N) {
            if (num % 2 == 0) {
                System.out.println(num);
                count++;
            }
            num++;
        }
    }
}
