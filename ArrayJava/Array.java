
import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        int even = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        for(int number : arr) {
            if (number % 2 == 0) {
                even++;
            }
        }
        System.out.println(even);
        scanner.close();
    }   
}
