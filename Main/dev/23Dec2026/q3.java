import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x1,x2,x3,x4,y1,y2,y3,y4;

        System.out.print("Enter x1 y1 x2 y2 x3 y3 x4 y4 ");

        x1 = sc.nextInt();
        y1 = sc.nextInt();
        x2 = sc.nextInt();
        y2 = sc.nextInt();
        x3 = sc.nextInt();
        y3 = sc.nextInt();
        x4 = sc.nextInt();
        y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        
        if (width > 0 && height > 0) {

            int area = width * height;

            System.out.println("Zones Overlap: Yes");
            System.out.println("Overlap Area: " + area + " sq.m");

        } else {

            System.out.println("Zones Overlap: No");
            System.out.println("Overlap Area: 0 sq.m");
        }

    }
}
