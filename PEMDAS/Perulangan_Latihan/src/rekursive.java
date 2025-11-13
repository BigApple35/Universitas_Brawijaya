public class rekursive {

    public static void recurs(int i) {
        if (i >= 6) {
            System.out.println(i);
        } else {
            recurs(i + 1);
        }
    }

    public static void main(String[] args) {
        recurs(0);
    }
}