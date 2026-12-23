import java.util.Scanner;

public class Problem4_ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour and minute: ");
        int hour = sc.nextInt();
        int minute = sc.nextInt();

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle: %.1f degrees%n", angle);

        sc.close();
    }
}
