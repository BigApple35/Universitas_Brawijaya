package PEMDAS.Praktikum_Fungsi;

public class soal2 {

public static void printPrime(int current, int remaining) {
    if (remaining == 0) return;

    if (isPrime(current)) {
        System.out.print(current + " ");
        printPrime(current + 1, remaining - 1);
    } else {
        printPrime(current + 1, remaining);
    }
}

public static boolean isPrime(int x) {
    if (x < 2) return false;
    for (int i = 2; i * i <= x; i++) {
        if (x % i == 0) return false;
    }
    return true;
}


    public static void main(String[] args) {
        System.out.println(" ");
        System.out.print("Deret Bilangan Prima: ");
        printPrime(2, 10);
    }
}
