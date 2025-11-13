import java.util.Scanner;
public class While {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);

        System.out.print("Input batas atas mulai perulangan: ");
        int batas = sc.nextInt();

        int baris = batas;

        while (baris >= 1) {
            int kolom = 1; 
            while (kolom <= baris) {
                System.out.print(kolom + " ");
                kolom++;
            }
            System.out.println(); 
            baris--; 
        }

        sc.close();
    }
}

    
    

