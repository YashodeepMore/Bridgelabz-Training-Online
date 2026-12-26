public class HollowDiamond {
    public static void main(String[] args) {
        int halfHeight = 4;

        // Upper half, including the middle row.
        for (int row = 1; row <= halfHeight; row++) {
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }

            for (int col = 1; col <= 2 * row - 1; col++) {
                if (col == 1 || col == 2 * row - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

        // Lower half.
        for (int row = halfHeight - 1; row >= 1; row--) {
            for (int space = 1; space <= halfHeight - row; space++) {
                System.out.print(" ");
            }

            for (int col = 1; col <= 2 * row - 1; col++) {
                if (col == 1 || col == 2 * row - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
