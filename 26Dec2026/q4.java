
public class q4 {
    public static void main(String[] args) {

        int[] a = {1, 7, 3, 6, 5, 6};

        int total = 0;
        int left = 0;

        
        for (int x : a) {
            total += x;
        }

        
        for (int i = 0; i < a.length; i++) {

            int right = total - left - a[i];

            if (left == right) {
                System.out.println("Balance Point: Slot " + (i + 1)
                        + " (Weight: " + a[i] + ")");
                return;
            }

            left += a[i];
        }

        System.out.println("No Balance Point");
    }
}

