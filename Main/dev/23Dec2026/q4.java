
public class q4 {
    public static void main(String[] args) {

        char season = 'S';
        int temp = 26;

        String mode = "";

        // Check season
        if (season == 'S') {

            if (temp > 28) {
                mode = "High Cool";
            } else if (temp >= 23) {
                mode = "Eco Cool";
            } else {
                mode = "Fan Only";
            }

            System.out.println("Season: Summer");

        }
        else if (season == 'W') {

            if (temp < 16) {
                mode = "High Heat";
            } else if (temp <= 22) {
                mode = "Eco Heat";
            } else {
                mode = "Fan Only";
            }

            System.out.println("Season: Winter");

        } else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Temp: " + temp + " C -> Mode: " + mode);
    }
}

