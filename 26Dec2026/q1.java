
public class q1 {
    public static void main(String[] args) {

        int n = 720;

        System.out.print("Prime Factors of " + n + ": [");

        

        for (int d = 2; d*d <= n; d++) {
            while (n % d == 0) {

                System.out.print(d);
                System.out.print(", ");
                n = n / d;
            }
        }

        if (n > 1) {
            System.out.print(n);
        }

        System.out.println("]");
    }
}
