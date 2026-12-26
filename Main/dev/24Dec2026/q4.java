
public class q4 {
    public static void main(String[] args){

        int n = 5;
        // int a[][] = new int[n][n];
        int prev[] = new int[n];
        int cur[] = new int[n];

        for (int i = 0; i< n; i++){

            for (int j = 0; j<= i; j++){
                
                if (j == 0 || j == i){
                    // a[i][j] = 1;
                    cur[j] = 1;
                }
                else{
                    // a[i][j] = a[i-1][j-1] + a[i-1][j];
                    cur[j] = prev[j-1] + prev[j];
                }

                System.out.print(cur[j] + " ");
            }
            // prev = cur.clone();
            int temp[] = prev;
            prev = cur;
            cur = temp;

            System.out.println();
        }
    }
}

