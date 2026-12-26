import java.util.HashSet;

public class LongestConsecutiveRun {
    public static void main(String[] args) {
        int[] numbers = {100, 4, 200, 1, 3, 2};

        HashSet<Integer> set = new HashSet<>();

        for (int number : numbers) {
            set.add(number);
        }

        int longest = 0;

        for (int number : set) {
            // Start counting only from the first number in a sequence.
            if (!set.contains(number - 1)) {
                int current = number;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > longest) {
                    longest = count;
                }
            }
        }

        System.out.println("Longest Consecutive Run Length: " + longest);
    }
}
