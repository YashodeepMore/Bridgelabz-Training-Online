import java.util.Scanner;

public class Problem6_BakeryBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bread loaves: ");
        int loaves = sc.nextInt();

        System.out.print("Enter number of butter buns: ");
        int buns = sc.nextInt();

        double loafTotal = loaves * 40.0;
        double bunTotal = buns * 15.0;
        double bagFee = 5.0;
        double total = loafTotal + bunTotal + bagFee;

        System.out.printf("Bread Loaves (%d x Rs 40.00): Rs %.2f%n", loaves, loafTotal);
        System.out.printf("Butter Buns (%d x Rs 15.00): Rs %.2f%n", buns, bunTotal);
        System.out.printf("Carry Bag Fee              : Rs %.2f%n", bagFee);
        System.out.printf("Total Payable               : Rs %.2f%n", total);

        sc.close();
    }
}
