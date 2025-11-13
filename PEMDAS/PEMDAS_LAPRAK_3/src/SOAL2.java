public class SOAL2 {
    public static void main(String[] args) {
        int tinggi = 5;
        int lebar = 6;

        for (int i = 0; i < tinggi; i++) {
            for (int j = 0; j < lebar; j++) {
                if (i == 0 || i == tinggi - 1) {
                    if (j < lebar - 1) {
                        System.out.print('D');
                    } else {
                        System.out.print(' ');
                    }
                } else {
                    if (j == 0 || j == lebar - 1) {
                        System.out.print('D');
                    } else {
                        System.out.print(' ');
                    }
                }
            }
            System.out.println();
        }
    }
}