
public class q3 {
    public static void main(String[] args) {

        int a[][] = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int found = 0;

        for (int i = 0; i < 3; i++) {

            
            int min = a[i][0];
            int col = 0;

            for (int j = 1; j < 3; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                    col = j;
                }
            }

            
            int max = 1;

            for (int k = 0; k < 3; k++) {
                if (a[k][col] > min) {
                    max = 0;
                    break;
                }
            }

            
            if (max == 1) {
                System.out.println("Saddle Point: " + min +
                    " at (Row " + (i + 1) +
                    ", Col " + (col + 1) + ")");
                found = 1;
            }
        }

        if (found == 0) {
            System.out.println("No Saddle Point Found");
        }
    }
}

