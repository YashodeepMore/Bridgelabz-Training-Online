import java.util.HashMap;

public class q5{
    public static void main(String[] args) {

        int[] a = {4, 7, 2, 7, 9, 2, 5};

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < a.length; i++) {

            if (map.containsKey(a[i])) {
                System.out.println("First Repeat Found: "
                        + a[i] + " (at Position " + (i + 1) + ")");
                return;
            }

            map.put(a[i], i);
        }

        System.out.println("No Repeating Element");
    }
}
