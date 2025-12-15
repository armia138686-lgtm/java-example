import java.util.Scanner;
public class Examle82 {
    public static void main(String[] args) {
        Scanner adad = new Scanner(System.in);
        System.out.print("adad ra vared konid= ");
        int x = adad.nextInt();
        int y =1;
        long z =0;
        while (x > 0) {
            int x2 = x % 2;
            z = z +(x2 * y);
            y *=10;
            x = x /2;
        }
        System.out.print(z);
    }
}
