public class ForLoop1 {
    public static void main(String[] args) {
        POOL x = new POOL();
        x.p = 2;
        x.x = 2;
        POOL y = new POOL();
        y.p = 4;
        y.x = 4;
        POOL z = new POOL();
        z.p = 3;
        z.x = 3;

        y = x;
        y = z;

        System.out.println(x.x);
}}
