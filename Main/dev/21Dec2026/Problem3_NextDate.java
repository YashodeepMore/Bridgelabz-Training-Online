import java.util.Scanner;

public class Problem3_NextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day, month and year: ");
        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int daysInMonth;

        if (month == 2) {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else if (month >= 1 && month <= 12) {
            daysInMonth = 31;
        } else {
            System.out.println("Invalid month.");
            sc.close();
            return;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);

        sc.close();
    }
}
