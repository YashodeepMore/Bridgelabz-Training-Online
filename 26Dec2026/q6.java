
public class q6 {
    public static void main(String[] args) {

        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};

        int[][] c = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {

                for (int k = 0; k < 2; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }

            }
        }

        System.out.println("Result Grid:");

        for (int i = 0; i < 2; i++) {
            System.out.print("[");
            for (int j = 0; j < 2; j++) {
                System.out.print(c[i][j]);

                if (j < 1) System.out.print(", ");
            }
            System.out.println("]");
        }
    }
}

// 1  2     5  6
// 3  4     7  8

// 1*5 + 2*7   1*6 + 2*8
// 3*5 + 4*7   3*6 + 4*8