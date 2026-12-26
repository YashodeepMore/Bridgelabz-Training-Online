import java.util.Scanner;

public class Problem2_FreightTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter weight in kg: ");
        double weight = sc.nextDouble();

        System.out.print("Is cargo hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is priority service selected? (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        if (zone == 'N') {
            rate = 12;
        } else if (zone == 'S') {
            rate = 15;
        } else if (zone == 'E') {
            rate = 18;
        } else if (zone == 'W') {
            rate = 14;
        } else {
            System.out.println("Invalid zone.");
            sc.close();
            return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = 0;
        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee        : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee: Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total   : Rs %.2f%n", total);

        sc.close();
    }
}
