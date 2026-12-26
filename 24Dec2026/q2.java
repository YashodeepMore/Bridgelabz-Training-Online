
public class q2 {
    public static void main(String[] args) {

        int a[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // {1, 4, 7}     {7, 4, 1}
        // {2, 5, 8}  -> {8, 5, 2}
        // {3, 6, 9}     {9, 6, 3}
        
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 3; j++) {

                int temp = a[i][j];
                a[i][j] = a[j][i];
                a[j][i] = temp;
            }
        }

        
        for (int i = 0; i < 3; i++) {
            int left = 0;
            int right = 2;

            while (left < right) {
                int temp = a[i][left];
                a[i][left] = a[i][right];
                a[i][right] = temp;

                left++;
                right--;
            }
        }

        
        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
