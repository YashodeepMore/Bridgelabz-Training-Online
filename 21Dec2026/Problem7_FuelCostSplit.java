import java.util.Scanner;

public class Problem7_FuelCostSplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total distance in km: ");
        double distance = sc.nextDouble();

        System.out.print("Enter mileage in km per litre: ");
        double mileage = sc.nextDouble();

        System.out.print("Enter petrol price per litre: ");
        double price = sc.nextDouble();

        System.out.print("Enter number of friends: ");
        int friends = sc.nextInt();

        if (mileage <= 0 || friends <= 0) {
            System.out.println("Mileage and number of friends must be positive.");
            sc.close();
            return;
        }

        double fuelNeeded = distance / mileage;
        double totalCost = fuelNeeded * price;
        double share = totalCost / friends;

        System.out.printf("Fuel Needed    : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head : Rs %.2f%n", share);

        sc.close();
    }
}
