package PEMDAS.Laprak4;
import java.util.ArrayList;
import java.util.Scanner;

public class MenuData {
    public static void main(String[] args) {
        ArrayList<Integer> data = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int pilihan = 0;

        do {
            System.out.println("Menu:");
            System.out.println("1. Input Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Average");
            System.out.println("4. Sum");
            System.out.println("5. Max");
            System.out.println("6. Min");
            System.out.println("7. Exit");
            System.out.print("Pilih menu (1-7): ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan data yang ingin diinput: ");
                    int n = sc.nextInt();
                    data.add(n);
                    break;

                case 2:
                    System.out.println("Data: " + data);
                    break;

                case 3:
                    if (data.size() > 0) {
                        int total = 0;
                        for (int i = 0; i < data.size(); i++) {
                            total += data.get(i);
                        }
                        double average = (double) total / data.size();
                        System.out.println("Average: " + average);
                    } else {
                        System.out.println("Data kosong.");
                    }
                    break;

                case 4:
                    if (data.size() > 0) {
                        int sum = 0;
                        for (int i = 0; i < data.size(); i++) {
                            sum += data.get(i);
                        }
                        System.out.println("Sum: " + sum);
                    } else {
                        System.out.println("Data kosong.");
                    }
                    break;

                case 5:
                    if (data.size() > 0) {
                        int max = data.get(0);
                        for (int i = 1; i < data.size(); i++) {
                            if (data.get(i) > max) {
                                max = data.get(i);
                            }
                        }
                        System.out.println("Max: " + max);
                    } else {
                        System.out.println("Data kosong.");
                    }
                    break;

                case 6:
                    if (data.size() > 0) {
                        int min = data.get(0);
                        for (int i = 1; i < data.size(); i++) {
                            if (data.get(i) < min) {
                                min = data.get(i);
                            }
                        }
                        System.out.println("Min: " + min);
                    } else {
                        System.out.println("Data kosong.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
                    break;
            }
        } while (pilihan != 7);

        sc.close();
    }
}