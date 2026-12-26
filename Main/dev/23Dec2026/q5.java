
public class q5 {
    public static void main(String[] args) {

        int code = 5;

        
        if ((code & 1) != 0) {
            System.out.println("View: Yes");
        } else {
            System.out.println("View: No");
        }

        if ((code & 2) != 0) {
            System.out.println("Edit: Yes");
        } else {
            System.out.println("Edit: No");
        }

        if ((code & 4) != 0) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }
    }
}

