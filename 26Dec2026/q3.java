
public class q3{
    public static void main(String[] args) {

        int[][] a = {
            {8, 1, 6},
            {3, 5, 7},
            {4, 9, 2}
        };

        int target = a[0][0] + a[0][1] + a[0][2];
        boolean magic = true;

        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum += a[i][j];
            }
            if (sum != target) {
                magic = false;
                break;
            }
        }

        for (int j = 0; j < 3 && magic; j++) {
            int sum = 0;
            for (int i = 0; i < 3; i++) {
                sum += a[i][j];
            }
            if (sum != target) {
                magic = false;
                break;
            }
        }

        
        int d1 = 0, d2 = 0;

        for (int i = 0; i < 3 && magic; i++) {
            d1 += a[i][i];
            d2 += a[i][2 - i];
        }

        if (d1 != target || d2 != target) {
            magic = false;
        }

        if (magic)
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        else
            System.out.println("Not Magic");
    }
}
